package com.example.scrapy.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.scrapy.data.remote.dto.NotificationResponseDto
import com.example.scrapy.data.repository.NotificationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NotificationUiState(
    val isLoading: Boolean = false,
    val notifications:
    List<NotificationResponseDto> =
        emptyList(),
    val errorMessage: String? = null
)
class NotificationViewModel(
    private val repository:
    NotificationRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            NotificationUiState()
        )

    val uiState:
            StateFlow<NotificationUiState> =
        _uiState.asStateFlow()

    fun loadNotifications() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            runCatching {
                repository.getNotifications()
            }.onSuccess { notifications ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        notifications =
                            notifications
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage =
                            throwable.message
                    )
                }
            }
        }
    }

    fun markAsRead(
        notificationId: Long
    ) {
        viewModelScope.launch {
            runCatching {
                repository.markAsRead(
                    notificationId
                )
            }.onSuccess {
                _uiState.update { state ->
                    state.copy(
                        notifications =
                            state.notifications.map {
                                    notification ->

                                if (
                                    notification.id ==
                                    notificationId
                                ) {
                                    notification.copy(
                                        isRead = true
                                    )
                                } else {
                                    notification
                                }
                            }
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        errorMessage =
                            throwable.message
                    )
                }
            }
        }
    }
}