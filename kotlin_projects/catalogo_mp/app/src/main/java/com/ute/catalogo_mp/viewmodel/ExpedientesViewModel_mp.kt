package com.ute.catalogo_mp.viewmodel

// viewmodel/ExpedientesViewModel.kt


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo_mp.model.Expediente
import com.ute.catalogo_mp.model.expedientesDeMuestra
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExpedientesViewModel : ViewModel() {

    // Estado privado mutable — solo el ViewModel lo modifica
    private val _expedientes = MutableStateFlow<List<Expediente>>(emptyList())
    // Estado público de solo lectura — la UI lo observa
    val expedientes: StateFlow<List<Expediente>> = _expedientes.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    // Lista completa en memoria — la fuente de verdad local
    private var todosLosExpedientes: List<Expediente> = emptyList()

    // init se ejecuta cuando el ViewModel se crea por primera vez
    init {
        cargarExpedientes()
    }

    private fun cargarExpedientes() {
        // viewModelScope.launch: coroutine segura atada al ViewModel
        viewModelScope.launch {
            _cargando.value = true
            delay(800) // simula latencia de red — en Paso 5 será una llamada real
            todosLosExpedientes = expedientesDeMuestra
            _expedientes.value = todosLosExpedientes
            _cargando.value = false
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        // Filtra la lista local sin llamar a la red
        _expedientes.value = if (query.isBlank()) {
            todosLosExpedientes
        } else {
            todosLosExpedientes.filter {
                it.caso.contains(query, ignoreCase = true) ||
                        it.delito.contains(query, ignoreCase = true)
            }
        }
    }

    fun recargar() { cargarExpedientes() }
}