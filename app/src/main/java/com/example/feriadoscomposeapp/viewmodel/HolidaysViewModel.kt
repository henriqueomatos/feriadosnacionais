package com.example.feriadoscomposeapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feriadoscomposeapp.model.Holiday
import com.example.feriadoscomposeapp.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    data class Success(val holidays: List<Holiday>) : UiState()
    data class Error(val message: String) : UiState()
}

class HolidaysViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    init {
        fetchHolidays(2025)
    }

    fun fetchHolidays(year: Int) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val result = RetrofitClient.api.getHolidays(year)
                _uiState.value = UiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "Erro desconhecido")
            }
        }
    }
}
