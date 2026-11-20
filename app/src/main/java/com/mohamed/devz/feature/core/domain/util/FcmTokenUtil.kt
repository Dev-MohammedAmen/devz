package com.mohamed.devz.feature.core.domain.util

import com.google.firebase.messaging.FirebaseMessaging
import com.mohamed.devz.feature.core.domain.repository.AccountRepository
import com.mohamed.devz.feature.core.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.tasks.await

object FcmTokenUtil {
    suspend fun saveCurrentToken(
        accountRepository: AccountRepository,
        userPreferencesRepository: UserPreferencesRepository,
    ) {
        val token = FirebaseMessaging.getInstance().token.await()
        val accountId = userPreferencesRepository.observeCurrentAccountId().first() ?: 0
        if (accountId != 0) {
            when (val result = accountRepository.getById(accountId)) {
                is Result.Success -> accountRepository.update(result.data.copy(fcmToken = token))
                is Result.Error -> {}
            }
        }
        FirebaseMessaging.getInstance().subscribeToTopic("announcements")
    }

    suspend fun clearCurrentToken(
        accountRepository: AccountRepository,
        userPreferencesRepository: UserPreferencesRepository,
    ) {
        val accountId = userPreferencesRepository.observeCurrentAccountId().first() ?: 0
        if (accountId == 0) return
        when (val result = accountRepository.getById(accountId)) {
            is Result.Success -> {
                if (result.data.fcmToken.isNotBlank()) {
                    accountRepository.update(result.data.copy(fcmToken = ""))
                }
            }
            is Result.Error -> {}
        }
    }
}
