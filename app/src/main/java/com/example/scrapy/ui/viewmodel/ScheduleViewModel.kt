package com.example.scrapy.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.scrapy.data.remote.dto.ScheduleCreateRequestDto
import com.example.scrapy.data.remote.dto.ScheduleResponseDto
import com.example.scrapy.data.repository.ScheduleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.onFailure

data class ScheduleUiState(
    val schedules: List<ScheduleResponseDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class ScheduleViewModel(
    private val repository: ScheduleRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(ScheduleUiState())

    val uiState: StateFlow<ScheduleUiState> =
        _uiState.asStateFlow()

    fun loadSchedules(
        year: Int,
        month: Int
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            runCatching {
                repository.getSchedules(year, month)
            }.onSuccess { schedules ->
                _uiState.update {
                    it.copy(
                        schedules = schedules,
                        isLoading = false
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = throwable.message
                    )
                }
            }
        }
    }

    fun createSchedule(
        request: ScheduleCreateRequestDto,
        onSuccess: (ScheduleResponseDto) -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            runCatching {
                repository.createSchedule(request)
            }.onSuccess { createdSchedule ->
                _uiState.update { state ->
                    state.copy(
                        schedules =
                            state.schedules + createdSchedule
                    )
                }

                onSuccess(createdSchedule)
            }.onFailure { throwable ->
                onFailure(
                    throwable.message
                        ?: "개인 일정 등록에 실패했습니다."
                )
            }
        }
    }
}