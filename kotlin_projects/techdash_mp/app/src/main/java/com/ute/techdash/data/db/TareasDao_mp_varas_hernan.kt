package com.ute.techdash.data.db

// ──────────────────────────────────────────────────────────────────
// Interfaz DAO con todas las consultas SQL de la tabla "expedientes".
// Las funciones que retornan Flow se actualizan solas al cambiar los datos.
// Las funciones suspend son operaciones puntuales (insertar, actualizar, etc.).
// ──────────────────────────────────────────────────────────────────

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpedientesDao_mp {

    // Flow — la UI se actualiza sola cuando cambian los datos
    @Query("SELECT * FROM expedientes ORDER BY prioridad DESC, creadaEn DESC")
    fun obtenerTodos(): Flow<List<ExpedienteEntity_mp>>

    @Query("SELECT * FROM expedientes WHERE cerrado = :cerrado ORDER BY prioridad DESC")
    fun obtenerPorEstado(cerrado: Boolean): Flow<List<ExpedienteEntity_mp>>

    @Query("SELECT * FROM expedientes WHERE titulo LIKE '%' || :busqueda || '%'")
    fun buscar(busqueda: String): Flow<List<ExpedienteEntity_mp>>

    @Query("SELECT COUNT(*) FROM expedientes WHERE cerrado = 0")
    fun contarAbiertos(): Flow<Int>

    // Suspend — operación puntual
    @Query("SELECT * FROM expedientes WHERE id = :id")
    suspend fun obtenerPorId(id: Int): ExpedienteEntity_mp?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(expediente: ExpedienteEntity_mp): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(expedientes: List<ExpedienteEntity_mp>)

    @Update
    suspend fun actualizar(expediente: ExpedienteEntity_mp)

    @Query("UPDATE expedientes SET cerrado = :cerrado WHERE id = :id")
    suspend fun toggleCerrado(id: Int, cerrado: Boolean)

    @Delete
    suspend fun eliminar(expediente: ExpedienteEntity_mp)

    @Query("DELETE FROM expedientes WHERE cerrado = 1")
    suspend fun eliminarCerrados()

    @Query("DELETE FROM expedientes")
    suspend fun eliminarTodos()
}