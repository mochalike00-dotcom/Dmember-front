package com.example.scrapy.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.scrapy.data.remote.dto.ItemResponseDto
import com.example.scrapy.data.remote.dto.ItemUpdateRequestDto
import com.example.scrapy.data.repository.ItemRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ItemUiState(
    val items: List<ItemResponseDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
class ItemViewModel(
    private val repository: ItemRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ItemUiState())
    val uiState: StateFlow<ItemUiState> = _uiState.asStateFlow()

    fun loadItems() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            runCatching {
                repository.getItems()
            }.onSuccess { items ->
                Log.d(
                    "ITEM_LOAD",
                    "아이템 조회 성공 count=${items.size}, items=$items"
                )

                _uiState.update {
                    it.copy(
                        items = items,
                        isLoading = false
                    )
                }
            }.onFailure { exception ->
                Log.e(
                    "ITEM_LOAD",
                    "아이템 조회 실패",
                    exception
                )
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = exception.message
                    )
                }
            }
        }
    }
    fun clearItems() {
        _uiState.value = ItemUiState()
    }

    fun updateItem(
        itemId: Long,
        request: ItemUpdateRequestDto,
        onSuccess: (ItemResponseDto) -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            runCatching {
                repository.updateItem(
                    itemId = itemId,
                    request = request
                )
            }.onSuccess { updatedItem ->
                _uiState.update { state ->
                    state.copy(
                        items = state.items.map { currentItem ->
                            if (currentItem.id == updatedItem.id) {
                                updatedItem
                            } else {
                                currentItem
                            }
                        },
                        errorMessage = null
                    )
                }

                onSuccess(updatedItem)
            }.onFailure { exception ->
                val message = exception.message ?: "게시물 수정에 실패했습니다."

                _uiState.update {
                    it.copy(errorMessage = message)
                }

                onFailure(message)
            }
        }
    }

    fun deleteItem(
        itemId: Long,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            runCatching {
                repository.deleteItem(itemId)
            }.onSuccess {
                _uiState.update { state ->
                    state.copy(
                        items = state.items.filterNot {
                            it.id == itemId
                        },
                        errorMessage = null
                    )
                }

                onSuccess()
            }.onFailure { exception ->
                val message = exception.message ?: "게시물 삭제에 실패했습니다."

                _uiState.update {
                    it.copy(errorMessage = message)
                }

                onFailure(message)
            }
        }
    }
}

