package com.ute.techdash.data.db

// ──────────────────────────────────────────────────────────────────
// Capa intermedia entre el DAO y el ViewModel.
// Abstrae el origen de los datos — el ViewModel no conoce Room directamente.
// Expone Flows públicos y operaciones suspend para la UI.
// ──────────────────────────────────────────────────────────────────

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ExpedientesRepository_mp(private val dao: ExpedientesDao_mp) {

    // Flows públicos
    val todosLosExpedientes: Flow<List<ExpedienteEntity_mp>>  = dao.obtenerTodos()
    val expedientesAbiertos: Flow<List<ExpedienteEntity_mp>> = dao.obtenerPorEstado(false)
    val contadorAbiertos: Flow<Int>             = dao.contarAbiertos()

    fun buscar(query: String): Flow<List<ExpedienteEntity_mp>> = dao.buscar(query)

    // Operaciones suspendidas
    suspend fun agregar(titulo: String, descripcion: String = "", prioridad: Int = 1): Long =
        dao.insertar(ExpedienteEntity_mp(titulo = titulo, descripcion = descripcion, prioridad = prioridad))

    suspend fun toggleCerrado(expediente: ExpedienteEntity_mp) =
        dao.toggleCerrado(expediente.id, !expediente.cerrado)

    suspend fun actualizar(expediente: ExpedienteEntity_mp) = dao.actualizar(expediente)

    suspend fun eliminar(expediente: ExpedienteEntity_mp) = dao.eliminar(expediente)

    suspend fun eliminarCerrados() = dao.eliminarCerrados()
}