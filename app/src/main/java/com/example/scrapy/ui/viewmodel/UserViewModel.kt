package com.example.scrapy.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.scrapy.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UserSettingUiState(
    val remindDaysBefore: Int = 0,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val errorMessage: String? = null
)

class UserViewModel(
    private val repository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserSettingUiState())
    val uiState: StateFlow<UserSettingUiState> = _uiState.asStateFlow()

    fun loadUserSetting() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            repository.getMe()
                .onSuccess { user ->
                    _uiState.update {
                        it.copy(
                            remindDaysBefore = user.remindDaysBefore ?: 0,
                            isLoading = false
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message
                        )
                    }
                }
        }
    }

    fun updateReminderSetting(daysBefore: Int) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isSaving = true,
                    errorMessage = null
                )
            }

            repository.updateReminderSetting(daysBefore)
                .onSuccess { user ->
                    _uiState.update {
                        it.copy(
                            remindDaysBefore = user.remindDaysBefore ?: daysBefore,
                            isSaving = false
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isSaving = false,
                            errorMessage = throwable.message
                        )
                    }
                }
        }
    }
}