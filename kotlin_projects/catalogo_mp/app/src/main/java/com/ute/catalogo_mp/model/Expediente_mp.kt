package com.ute.catalogo_mp.model

// Expediente local — usado en los pasos 1 al 4
data class Expediente(
    val id:         Int,
    val caso:       String,
    val recompensa: Double,
    val delito:     String,
    val evidencias: Int,
    val abierto:    Boolean = true,
    val detective:  String  = "Hernán Varas"
)

// Expediente de la API — mapea el JSON de los pasos 5 y 6
data class ExpedienteApi(
    val id:         Int,
    val case_name:  String,
    val slug:       String,
    val reward:     String,
    val evidences:  Int,
    val is_open:    Boolean,
    val url_image:  String,
    val crime_name: String
)

data class PaginatedResponse(
    val count:    Int,
    val next:     String?,
    val previous: String?,
    val results:  List<ExpedienteApi>
)

// Datos locales de muestra para los primeros pasos
val expedientesDeMuestra = listOf(
    Expediente(1, "Robo a joyería Central",     5000.00,  "Robos",        15),
    Expediente(2, "Fraude en cooperativa",      12000.00, "Fraudes",      8),
    Expediente(3, "Hurto de vehículo",          1500.00,  "Robos",        42, abierto = false),
    Expediente(4, "Homicidio calle Ronda",      25000.00, "Homicidios",   23),
    Expediente(5, "Secuestro exprés",           15000.00, "Secuestros",   11),
    Expediente(6, "Estafa informática",         3000.00,  "Ciberdelitos", 30),
    Expediente(7, "Contrabando en frontera",    8000.00,  "Contrabando",  19),
    Expediente(8, "Vandalismo en parque",       500.00,   "Faltas",       55),
)
