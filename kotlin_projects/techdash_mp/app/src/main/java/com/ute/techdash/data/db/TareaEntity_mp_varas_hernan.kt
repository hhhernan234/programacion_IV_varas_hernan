package com.ute.techdash.data.db

// ──────────────────────────────────────────────────────────────────
// Define las tablas de la base de datos Room.
// @Entity "expedientes" con prioridad (1=baja, 2=media, 3=alta) y etiqueta.
// ExpedienteConEtiqueta_mp es una proyección de JOIN — no es una tabla.
// ──────────────────────────────────────────────────────────────────


import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation

// Tabla: expedientes
@Entity(tableName = "expedientes")
data class ExpedienteEntity_mp(
    @PrimaryKey(autoGenerate = true)
    val id:          Int     = 0,
    val titulo:      String,
    val descripcion: String  = "",
    val cerrado:  Boolean = false,
    val prioridad:   Int     = 1,        // 1=baja, 2=media, 3=alta
    val creadaEn:    Long    = System.currentTimeMillis(),
    val etiqueta:    String  = ""
)

// Tabla: etiquetas
@Entity(tableName = "etiquetas")
data class EtiquetaEntity_mp(
    @PrimaryKey(autoGenerate = true)
    val id:     Int    = 0,
    val nombre: String,
    val color:  String = "#1976D2"
)

// Relación: expediente con su etiqueta (join)
data class ExpedienteConEtiqueta_mp(
    @Embedded val expediente:     ExpedienteEntity_mp,
    @Relation(
        parentColumn = "etiqueta",
        entityColumn = "nombre"
    )
    val etiquetaObj: EtiquetaEntity_mp?
)