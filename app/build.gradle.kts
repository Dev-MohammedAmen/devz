import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.google.gms.google.services) apply false
}

// Firebase config is optional so a clean checkout can still configure/build.
if (file("google-services.json").exists()) {
    apply(plugin = "com.google.gms.google-services")
}

val localPropertiesFile = rootProject.file("local.properties")
val localProperties = Properties().apply {
    if (localPropertiesFile.exists()) {
        localPropertiesFile.inputStream().use { load(it) }
    }
}

private data class ConfigSource(val label: String, val value: (String) -> String?)

private fun ConfigSource.keysPresent(keys: List<String>): Set<String> =
    keys.filter { value(it)?.isNotBlank() == true }.toSet()

/**
 * Resolves [keys] atomically from the first source that provides any of them.
 * Paired values must never be mixed across sources; if the first source with a
 * value is incomplete, configuration fails instead of falling through.
 */
fun requiredConfigPair(label: String, vararg keys: String): Map<String, String> {
    require(keys.size >= 2) { "Paired config '$label' needs at least two keys" }

    val keyList = keys.toList()
    val sources = listOf(
        ConfigSource("Gradle properties (-P)") { key -> providers.gradleProperty(key).orNull },
        ConfigSource("local.properties") { key -> localProperties.getProperty(key) },
        ConfigSource("environment variables") { key -> System.getenv(key) },
    )

    for (source in sources) {
        val present = source.keysPresent(keyList)
        if (present.isEmpty()) continue

        val missing = keyList - present
        if (missing.isNotEmpty()) {
            throw GradleException(
                "$label config must come from a single source. " +
                    "${source.label} provides ${present.joinToString()} but is missing " +
                    "${missing.joinToString()}. Do not mix sources; supply all " +
                    "(${keyList.joinToString()}) in ${source.label}."
            )
        }

        logger.lifecycle("$label config loaded from ${source.label}")
        return keyList.associateWith { key -> source.value(key)!! }
    }

    throw GradleException(
        "Missing $label config (${keyList.joinToString()}). Supply all keys in one of: " +
            sources.joinToString { it.label } + "."
    )
}

val supabaseConfig = requiredConfigPair("Supabase", "SUPABASE_URL", "SUPABASE_ANON_KEY")
val supabaseUrl = supabaseConfig.getValue("SUPABASE_URL")
val supabaseAnonKey = supabaseConfig.getValue("SUPABASE_ANON_KEY")

android {
    namespace = "com.mohamed.devz"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.mohamed.devz"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        buildConfigField("String", "SUPABASE_URL", "\"$supabaseUrl\"")
        buildConfigField("String", "SUPABASE_ANON_KEY", "\"$supabaseAnonKey\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }
}

tasks.register("checkDocVersions") {
    group = "verification"
    description = "Fails when README toolchain versions drift from the version catalog or wrapper."
    doLast {
        val catalog = rootProject.file("gradle/libs.versions.toml").readText()
        fun catalogVersion(key: String): String =
            Regex("""^$key\s*=\s*"([^"]+)"""", RegexOption.MULTILINE)
                .find(catalog)?.groupValues?.get(1)
                ?: throw GradleException("Missing '$key' in gradle/libs.versions.toml")

        val wrapper = rootProject.file("gradle/wrapper/gradle-wrapper.properties").readText()
        val gradleVersion = Regex("""gradle-(\d+\.\d+\.\d+)-bin""")
            .find(wrapper)?.groupValues?.get(1)
            ?: throw GradleException("Could not read Gradle version from gradle-wrapper.properties")

        val readme = rootProject.file("README.md").readText()
        mapOf(
            "Kotlin" to catalogVersion("kotlin"),
            "AGP" to catalogVersion("agp"),
            "Gradle" to gradleVersion,
            "Compose BOM" to catalogVersion("composeBom").substringBeforeLast('.'),
        ).forEach { (label, version) ->
            if (!readme.contains(version)) {
                throw GradleException("README '$label' is stale: expected '$version' to be declared in README.md")
            }
        }
    }
}

tasks.named("check") {
    dependsOn("checkDocVersions")
}

tasks.withType<Test>().configureEach {
    systemProperty("robolectric.graphicsMode", "NATIVE")
    systemProperty("roborazzi.test.record", "true")
    systemProperty(
        "roborazzi.output.dir",
        rootProject.projectDir.resolve("docs/screenshots").absolutePath,
    )
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.firebase.messaging)
    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(platform(libs.androidx.compose.bom))
    testImplementation(libs.androidx.ui.test.junit4)
    testImplementation(libs.roborazzi)
    testImplementation(libs.roborazzi.compose)
    testImplementation(libs.robolectric)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // icon
    implementation(libs.androidx.material.icons.extended)

    // hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    // DataStore
    implementation(libs.androidx.datastore.preferences)

    // Serialization
    implementation(libs.kotlinx.serialization.json)

    // Coil
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)

    // Supabase
    implementation(platform(libs.bom))
    implementation(libs.postgrest.kt)
    implementation(libs.storage.kt)
    implementation(libs.ktor.client.android)
}