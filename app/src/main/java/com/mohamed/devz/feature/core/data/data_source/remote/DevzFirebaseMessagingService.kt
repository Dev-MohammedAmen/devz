package com.mohamed.devz.feature.core.data.data_source.remote

import android.Manifest
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.mohamed.devz.MainActivity
import com.mohamed.devz.R
import com.mohamed.devz.feature.core.domain.repository.AccountRepository
import com.mohamed.devz.feature.core.domain.repository.UserPreferencesRepository
import com.mohamed.devz.feature.core.domain.util.Result
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.util.concurrent.atomic.AtomicInteger
import jakarta.inject.Inject

@AndroidEntryPoint
class DevzFirebaseMessagingService : FirebaseMessagingService() {

    @Inject
    lateinit var accountRepository: AccountRepository

    @Inject
    lateinit var userPreferencesRepository: UserPreferencesRepository

    @Deprecated("Deprecated in Java")
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        saveToken(token)
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        val data = message.data
        val title = message.notification?.title ?: data["title"] ?: "DevZ"
        val body = message.notification?.body ?: data["body"] ?: data["message"] ?: ""
        val questionId = data["questionId"]?.toIntOrNull()
        val actorId = data["actorId"]?.toIntOrNull()
        val jobId = data["jobId"]?.toIntOrNull()
        val reportId = data["reportId"]?.toIntOrNull()

        showNotification(title, body, questionId, actorId, jobId, reportId)
    }

    private fun saveToken(token: String) {
        runBlocking {
            val accountId =
                userPreferencesRepository.observeCurrentAccountId().first() ?: return@runBlocking
            if (accountId == 0) return@runBlocking
            when (val result = accountRepository.getById(accountId)) {
                is Result.Success -> {
                    val updated = result.data.copy(fcmToken = token)
                    accountRepository.update(updated)
                }

                is Result.Error -> {

                }
            }
        }
    }

    private fun showNotification(title: String, body: String, questionId: Int?, actorId: Int?, jobId: Int?, reportId: Int?) {
        val notificationId = nextNotificationId.getAndIncrement()
        val needsPermission =
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
                    PackageManager.PERMISSION_GRANTED

        // Never launch an Activity from the background. When permission is missing,
        // the notification tap is what opens MainActivity and prompts for it.
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            if (needsPermission) putExtra(EXTRA_REQUEST_PERMISSION, true)
            questionId?.let { putExtra("questionId", it) }
            actorId?.let { putExtra("actorId", it) }
            jobId?.let { putExtra("jobId", it) }
            reportId?.let { putExtra("reportId", it) }
        }

        val pendingIntent = PendingIntent.getActivity(
            this,
            notificationId,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notification = NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification_small)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        // Android 13+ blocks posting until permission is granted; don't crash the
        // message callback in that case.
        try {
            NotificationManagerCompat.from(this).notify(notificationId, notification)
        } catch (_: SecurityException) {
        }
    }

    companion object {
        const val NOTIFICATION_CHANNEL_ID = "DevZ_Notifications"
        const val EXTRA_REQUEST_PERMISSION = "request_notification_permission"
        private val nextNotificationId = AtomicInteger(System.currentTimeMillis().toInt())
    }
}