package com.example.quoteappnuevo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    data class Success(val quote: Quote) : UiState()
    data class Error(val message: String) : UiState()
}

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    init {
        fetchNewQuote()
    }

    fun fetchNewQuote() {
        viewModelScope.launch {

            _uiState.value = UiState.Loading

            try {
                val response = RetrofitInstance.api.getQuote()

                if (response.isNotEmpty()) {
                    _uiState.value = UiState.Success(response[0])
                } else {
                    _uiState.value = UiState.Error("No se encontraron frases en esta categoría.")
                }

            } catch (e: Exception) {

                val errorMessage = when {
                    e.message?.contains("Unable to resolve host") == true ->
                        "Error de conexión. Verifica tu internet."
                    e.message?.contains("401") == true ->
                        "API Key inválida. Verifica tu clave en ApiService.kt"
                    e.message?.contains("400") == true ->
                        "Solicitud incorrecta. Revisa los parámetros."
                    else ->
                        "Error inesperado: ${e.localizedMessage}"
                }

                _uiState.value = UiState.Error(errorMessage)
            }
        }
    }
}