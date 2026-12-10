package com.fatur.sinemalist.ui.components

import androidx.core.app.NotificationCompat.MessagingStyle.Message

sealed interface UiState<out T> {

    data object Loading :UiState<Nothing>

    data class Success<T>(
        val data:T
    ): UiState<T>

    data class Error(
        val message: String
    ) : UiState<Nothing>
}