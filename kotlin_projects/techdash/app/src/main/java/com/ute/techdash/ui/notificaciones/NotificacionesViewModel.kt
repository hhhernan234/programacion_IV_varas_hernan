package com.ute.techdash.ui.notificaciones

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.techdash.notificaciones.TokenFcmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// El valor por defecto en el constructor es lo que evita el crash del tutorial:
// viewModel() sin factory solo puede crear ViewModels con constructor sin argumentos.
class NotificacionesViewModel(
    private val tokenRepo: TokenFcmRepository = TokenFcmRepository()
) : ViewModel() {

    private val _token = MutableStateFlow("")
    val token: StateFlow<String> = _token.asStateFlow()

    private val _suscripciones = MutableStateFlow(setOf<String>())
    val suscripciones: StateFlow<Set<String>> = _suscripciones.asStateFlow()

    init {
        viewModelScope.launch {
            _token.value = tokenRepo.obtenerToken() ?: ""
        }
    }

    fun toggleTopic(topic: String, suscribir: Boolean) {
        viewModelScope.launch {
            if (suscribir) {
                tokenRepo.suscribirA(topic)
                _suscripciones.update { it + topic }
            } else {
                tokenRepo.desuscribirDe(topic)
                _suscripciones.update { it - topic }
            }
        }
    }
}
