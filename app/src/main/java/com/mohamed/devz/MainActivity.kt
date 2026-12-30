package com.mohamed.devz

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.core.os.LocaleListCompat
import com.mohamed.devz.feature.core.data.data_source.remote.DevzFirebaseMessagingService
import com.mohamed.devz.feature.core.domain.repository.UserPreferencesRepository
import com.mohamed.devz.feature.settings.presentation.AppLanguage
import com.mohamed.devz.feature.splash.presentation.LaunchPlaceholder
import com.mohamed.devz.navigation.DevzNavHost
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.ThemeMode
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

data class PendingDeepLink(
    val questionId: Int? = null,
    val actorId: Int? = null,
    val jobId: Int? = null,
    val reportId: Int? = null,
)

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    @Inject
    lateinit var userPreferencesRepository: UserPreferencesRepository

    private val _pendingDeepLink = MutableStateFlow<PendingDeepLink?>(null)

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { /* Notifications are posted by the service; nothing to replay here. */ }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // The first frame repeats the launch screen, so swap them without an animation.
            splashScreen.setOnExitAnimationListener { it.remove() }
        }
        parseDeepLink(intent)

        if (intent?.getBooleanExtra(DevzFirebaseMessagingService.EXTRA_REQUEST_PERMISSION, false) == true) {
            requestNotificationPermission()
        }

        enableEdgeToEdge()
        setContent {
            // Read persisted appearance settings before the first themed frame so
            // there is no theme flash. Until loaded we keep showing the launch screen.
            val themeModeFlow = remember {
                userPreferencesRepository.observeThemeMode().map { ThemeMode.fromStorage(it) }
            }
            val languageFlow = remember {
                userPreferencesRepository.observeLanguage().map { AppLanguage.fromStorage(it) }
            }
            val themeMode by themeModeFlow.collectAsState(initial = null)
            val language by languageFlow.collectAsState(initial = null)

            // Apply the locale only when it differs from the currently active one,
            // otherwise AppCompat would recreate the activity in a loop.
            LaunchedEffect(language) {
                language?.let { applyLocaleIfNeeded(it) }
            }

            val resolvedTheme = themeMode
            if (resolvedTheme == null) {
                LaunchPlaceholder()
                return@setContent
            }

            DevzTheme(themeMode = resolvedTheme) {
                Scaffold(
                    contentWindowInsets = WindowInsets.safeDrawing
                ) { innerPadding ->
                    DevzNavHost(
                        pendingDeepLink = _pendingDeepLink,
                        onDeepLinkHandled = { _pendingDeepLink.value = null },
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .consumeWindowInsets(innerPadding)
                    )
                }
            }
        }
    }

    /**
     * Syncs the app locale with [language]. No-op when the desired locale is
     * already active (prevents AppCompat's recreate loop).
     */
    private fun applyLocaleIfNeeded(language: AppLanguage) {
        val desired = language.localeTag
            ?.let { LocaleListCompat.forLanguageTags(it) }
            ?: LocaleListCompat.getEmptyLocaleList()
        val active = AppCompatDelegate.getApplicationLocales()
        if (desired.toLanguageTags() != active.toLanguageTags()) {
            AppCompatDelegate.setApplicationLocales(desired)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        parseDeepLink(intent)
        if (intent.getBooleanExtra(DevzFirebaseMessagingService.EXTRA_REQUEST_PERMISSION, false)) {
            requestNotificationPermission()
        }
    }

    private fun parseDeepLink(intent: Intent?) {
        _pendingDeepLink.value = PendingDeepLink(
            questionId = intent?.getIntExtra("questionId", 0)?.takeIf { it > 0 },
            actorId = intent?.getIntExtra("actorId", 0)?.takeIf { it > 0 },
            jobId = intent?.getIntExtra("jobId", 0)?.takeIf { it > 0 },
            reportId = intent?.getIntExtra("reportId", 0)?.takeIf { it > 0 },
        )
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
                PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
}
