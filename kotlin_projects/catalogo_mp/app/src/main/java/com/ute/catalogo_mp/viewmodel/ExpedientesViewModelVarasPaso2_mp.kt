package com.ute.catalogo_mp.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo_mp.model.Expediente
import com.ute.catalogo_mp.model.expedientesDeMuestra
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// sealed class en el mismo archivo del ViewModel — alternativa: archivo propio
sealed class UiState<out T> {
    object Loading                        : UiState<Nothing>()
    data class Success<T>(val data: T)    : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

class ExpedientesViewModelVarasPaso2 : ViewModel() {

    // Un solo StateFlow con todos los estados posibles
    private val _uiState = MutableStateFlow<UiState<List<Expediente>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Expediente>>> = _uiState.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private var todosLosExpedientes: List<Expediente> = emptyList()

    init { cargarExpedientes() }

    fun cargarExpedientes(simularError: Boolean = false) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            delay(800)

            if (simularError) {
                // En el Paso 5 esto vendrá de una excepción real de Retrofit
                _uiState.value = UiState.Error("Error de conexión (simulado)")
                return@launch
            }

            try {
                todosLosExpedientes = expedientesDeMuestra
                _uiState.value = UiState.Success(todosLosExpedientes)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Error desconocido")
            }
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        val actual = _uiState.value
        if (actual is UiState.Success) {
            _uiState.value = UiState.Success(
                if (query.isBlank()) todosLosExpedientes
                else todosLosExpedientes.filter {
                    it.caso.contains(query, ignoreCase = true) ||
                            it.delito.contains(query, ignoreCase = true)
                }
            )
        }
    }

    fun recargar() { cargarExpedientes() }
}