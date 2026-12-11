package com.ute.techdash.ui.expedientes

// ──────────────────────────────────────────────────────────────────
// ViewModel de la lista de expedientes. Combina filtro + búsqueda + contador
// en un único StateFlow<ExpedientesUiState_mp> usando combine + flatMapLatest.
// La factory construye ExpedientesRepository_mp a partir de AppDatabase_mp.
// ──────────────────────────────────────────────────────────────────

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ute.techdash.data.db.AppDatabase_mp
import com.ute.techdash.data.db.ExpedienteEntity_mp
import com.ute.techdash.data.db.ExpedientesRepository_mp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ExpedientesUiState_mp(
    val expedientes:     List<ExpedienteEntity_mp> = emptyList(),
    val abiertos: Int               = 0,
    val busqueda:   String            = "",
    val filtro:     FiltroExpedientes_mp      = FiltroExpedientes_mp.TODOS
)

enum class FiltroExpedientes_mp { TODOS, ABIERTOS, CERRADOS }

class ExpedientesViewModel_mp(
    private val repositorio: ExpedientesRepository_mp
) : ViewModel() {

    private val _filtro   = MutableStateFlow(FiltroExpedientes_mp.TODOS)
    private val _busqueda = MutableStateFlow("")

    // Combinar filtro + búsqueda en un solo Flow de estado
    val uiState: StateFlow<ExpedientesUiState_mp> = combine(
        _filtro,
        _busqueda,
        repositorio.contadorAbiertos
    ) { filtro, busqueda, abiertos ->
        Triple(filtro, busqueda, abiertos)
    }.flatMapLatest { (filtro, busqueda, abiertos) ->
        val flujoDatos = when {
            busqueda.isNotBlank() -> repositorio.buscar(busqueda)
            filtro == FiltroExpedientes_mp.ABIERTOS  ->
                repositorio.expedientesAbiertos
            filtro == FiltroExpedientes_mp.CERRADOS ->
                repositorio.todosLosExpedientes.map { it.filter { t -> t.cerrado } }
            else -> repositorio.todosLosExpedientes
        }
        flujoDatos.map { expedientes ->
            ExpedientesUiState_mp(
                expedientes     = expedientes,
                abiertos = abiertos,
                busqueda   = busqueda,
                filtro     = filtro
            )
        }
    }.stateIn(
        scope            = viewModelScope,
        started          = SharingStarted.WhileSubscribed(5_000),
        initialValue     = ExpedientesUiState_mp()
    )

    fun setBusqueda(q: String)       { _busqueda.value = q }
    fun setFiltro(f: FiltroExpedientes_mp)   { _filtro.value   = f }

    fun agregar(titulo: String, descripcion: String = "", prioridad: Int = 1) {
        if (titulo.isBlank()) return
        viewModelScope.launch { repositorio.agregar(titulo, descripcion, prioridad) }
    }

    fun toggleCerrado(expediente: ExpedienteEntity_mp) {
        viewModelScope.launch { repositorio.toggleCerrado(expediente) }
    }

    fun eliminar(expediente: ExpedienteEntity_mp) {
        viewModelScope.launch { repositorio.eliminar(expediente) }
    }

    fun eliminarCerrados() {
        viewModelScope.launch { repositorio.eliminarCerrados() }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val db = AppDatabase_mp.getInstance(context)
                return ExpedientesViewModel_mp(ExpedientesRepository_mp(db.expedientesDao())) as T
            }
        }
    }
}