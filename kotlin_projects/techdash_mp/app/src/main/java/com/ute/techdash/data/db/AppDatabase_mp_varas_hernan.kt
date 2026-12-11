package com.ute.techdash.data.db

// ──────────────────────────────────────────────────────────────────
// Punto de entrada único a la base de datos SQLite via Room.
// Singleton con @Volatile para seguridad en hilos concurrentes.
// fallbackToDestructiveMigration() → durante desarrollo borra y recrea la BD.
// ──────────────────────────────────────────────────────────────────


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities  = [ExpedienteEntity_mp::class, EtiquetaEntity_mp::class],
    version   = 1,
    exportSchema = false
)
abstract class AppDatabase_mp : RoomDatabase() {
    abstract fun expedientesDao(): ExpedientesDao_mp

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase_mp? = null

        fun getInstance(context: Context): AppDatabase_mp {
            return INSTANCE ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase_mp::class.java,
                    "app_database_mp"
                )
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Datos de ejemplo para el inspector Hernan Varas
                            db.execSQL("INSERT INTO expedientes (titulo, descripcion, cerrado, prioridad, creadaEn, etiqueta) VALUES ('EXP-2026-001 Robo agravado', 'Banco Central', 0, 3, 1, 'robo')")
                            db.execSQL("INSERT INTO expedientes (titulo, descripcion, cerrado, prioridad, creadaEn, etiqueta) VALUES ('EXP-2026-002 Fraude bancario', 'Delitos económicos', 0, 2, 2, 'fraude')")
                            db.execSQL("INSERT INTO expedientes (titulo, descripcion, cerrado, prioridad, creadaEn, etiqueta) VALUES ('EXP-2026-003 Hurto menor', 'Comisaría Sur', 1, 1, 3, 'hurto')")
                            // Datos iniciales (seed)
                        }
                    })
                    // Manejo de migraciones
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
                db
            }
        }
    }
}