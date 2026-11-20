package com.mohamed.devz.feature.core.data.data_source.local

import android.content.Context
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject
import java.security.KeyFactory
import java.security.PrivateKey
import java.security.Signature
import java.io.File
import java.security.spec.PKCS8EncodedKeySpec
import java.util.Base64
import jakarta.inject.Inject
import jakarta.inject.Singleton

private const val TAG = "FcmPushSender"

@Singleton
class FcmPushSender @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val json = Json { ignoreUnknownKeys = true }
    private val httpClient = HttpClient(Android)

    private var cachedAccessToken: Pair<String, Long>? = null
    private val tokenRefreshMutex = Mutex()

    private data class ServiceAccountConfig(
        val projectId: String,
        val privateKeyPem: String,
        val clientEmail: String,
        val tokenUri: String,
    )

    private val config: ServiceAccountConfig by lazy {
        // The key is not a compile-time resource so a clean checkout builds without it.
        val rawId = context.resources.getIdentifier(
            SERVICE_ACCOUNT_FILE_NAME.removeSuffix(".json"),
            "raw",
            context.packageName,
        )
        val text = if (rawId != 0) {
            context.resources.openRawResource(rawId).bufferedReader().use { it.readText() }
        } else {
            val deployedFile = File(context.filesDir, SERVICE_ACCOUNT_FILE_NAME)
            if (!deployedFile.exists()) {
                throw IllegalStateException(
                    "Missing FCM service account. Add 'app/src/main/res/raw/$SERVICE_ACCOUNT_FILE_NAME' " +
                        "locally or push it to '${deployedFile.absolutePath}'."
                )
            }
            deployedFile.readText()
        }
        val obj = json.decodeFromString<JsonObject>(text)
        ServiceAccountConfig(
            projectId = requireNotNull(obj["project_id"]) { "fcm_service_account.json is missing project_id" }.jsonPrimitive.content,
            privateKeyPem = requireNotNull(obj["private_key"]) { "fcm_service_account.json is missing private_key" }.jsonPrimitive.content,
            clientEmail = requireNotNull(obj["client_email"]) { "fcm_service_account.json is missing client_email" }.jsonPrimitive.content,
            tokenUri = requireNotNull(obj["token_uri"]) { "fcm_service_account.json is missing token_uri" }.jsonPrimitive.content,
        )
    }

    private val privateKey: PrivateKey by lazy {
        val pem = config.privateKeyPem
            .replace("-----BEGIN PRIVATE KEY-----", "")
            .replace("-----END PRIVATE KEY-----", "")
            .replace("\\s".toRegex(), "")
        val der = Base64.getDecoder().decode(pem)
        val keySpec = PKCS8EncodedKeySpec(der)
        KeyFactory.getInstance("RSA").generatePrivate(keySpec)
    }

    suspend fun sendPush(
        fcmToken: String,
        title: String,
        body: String,
        questionId: Int?,
        type: String,
        actorId: Int? = null,
        jobId: Int? = null,
        reportId: Int? = null,
    ) = withContext(Dispatchers.IO) {
        try {
            val accessToken = getAccessToken()
            val projectId = config.projectId

            val messageBody = buildJsonObject {
                putJsonObject("message") {
                    put("token", fcmToken)
                    putJsonObject("notification") {
                        put("title", title)
                        put("body", body)
                    }
                    putJsonObject("data") {
                        put("type", type)
                        when {
                            reportId != null -> put("reportId", reportId.toString())
                            type == "follower" && actorId != null -> put("actorId", actorId.toString())
                            type == "job" && jobId != null -> put("jobId", jobId.toString())
                            else -> put("questionId", questionId?.toString() ?: "")
                        }
                    }
                }
            }

            val response = httpClient.post("https://fcm.googleapis.com/v1/projects/$projectId/messages:send") {
                header("Authorization", "Bearer $accessToken")
                contentType(ContentType.Application.Json)
                setBody(messageBody.toString())
            }
            if (!response.status.isSuccess()) {
                Log.e(TAG, "Failed to send push notification: HTTP ${response.status} ${response.bodyAsText()}")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to send push notification", e)
        }
    }

    suspend fun sendPushToTopic(
        topic: String,
        title: String,
        body: String,
        type: String,
    ) = withContext(Dispatchers.IO) {
        try {
            val accessToken = getAccessToken()
            val projectId = config.projectId

            val messageBody = buildJsonObject {
                putJsonObject("message") {
                    put("topic", topic)
                    putJsonObject("notification") {
                        put("title", title)
                        put("body", body)
                    }
                    putJsonObject("data") {
                        put("type", type)
                    }
                }
            }

            val response = httpClient.post("https://fcm.googleapis.com/v1/projects/$projectId/messages:send") {
                header("Authorization", "Bearer $accessToken")
                contentType(ContentType.Application.Json)
                setBody(messageBody.toString())
            }
            if (!response.status.isSuccess()) {
                Log.e(TAG, "Failed to send topic push notification: HTTP ${response.status} ${response.bodyAsText()}")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to send topic push notification", e)
        }
    }

    private suspend fun getAccessToken(): String {
        cachedAccessToken?.let { (token, expiresAt) ->
            if (System.currentTimeMillis() / 1000 < expiresAt - 60) return token
        }

        return tokenRefreshMutex.withLock {
            val now = System.currentTimeMillis() / 1000
            cachedAccessToken?.let { (token, expiresAt) ->
                if (now < expiresAt - 60) return@withLock token
            }

            val jwt = createJwt()
            val response = httpClient.post(config.tokenUri) {
                contentType(ContentType.Application.FormUrlEncoded)
                setBody("grant_type=urn:ietf:params:oauth:grant-type:jwt-bearer&assertion=$jwt")
            }
            if (!response.status.isSuccess()) {
                throw IllegalStateException("FCM token request failed: HTTP ${response.status}: ${response.bodyAsText()}")
            }
            val result = json.decodeFromString<JsonObject>(response.bodyAsText())
            val accessToken = requireNotNull(result["access_token"]) { "FCM token response is missing access_token" }.jsonPrimitive.content
            val expiresIn = requireNotNull(result["expires_in"]) { "FCM token response is missing expires_in" }.jsonPrimitive.content.toLong()
            cachedAccessToken = Pair(accessToken, now + expiresIn)
            accessToken
        }
    }

    private fun createJwt(): String {
        val now = System.currentTimeMillis() / 1000
        val header = buildJsonObject {
            put("alg", "RS256")
            put("typ", "JWT")
        }
        val payload = buildJsonObject {
            put("iss", config.clientEmail)
            put("scope", "https://www.googleapis.com/auth/firebase.messaging")
            put("aud", config.tokenUri)
            put("exp", now + 3600)
            put("iat", now)
        }

        val headerB64 = base64UrlEncode(header.toString().toByteArray())
        val payloadB64 = base64UrlEncode(payload.toString().toByteArray())
        val signingInput = "$headerB64.$payloadB64"

        val signature = Signature.getInstance("SHA256withRSA").apply {
            initSign(privateKey)
            update(signingInput.toByteArray())
        }.sign()
        val signatureB64 = base64UrlEncode(signature)

        return "$signingInput.$signatureB64"
    }

    private fun base64UrlEncode(bytes: ByteArray): String {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
    }

    companion object {
        const val SERVICE_ACCOUNT_FILE_NAME = "fcm_service_account.json"
    }
}
