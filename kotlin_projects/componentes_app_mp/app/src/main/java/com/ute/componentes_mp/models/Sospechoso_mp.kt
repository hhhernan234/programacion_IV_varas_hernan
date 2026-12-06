// model/Sospechoso.kt
package com.ute.componentes_mp.models

data class Sospechoso(
    val id:          Int,
    val nombre:      String,
    val email:       String,
    val telefono:    String,
    val prioritario: Boolean = false
)

// Lista de muestra — la usamos en todos los pasos
val sospechososDeMuestra = listOf(
    Sospechoso(1, "Carlos Rojas",   "carlos.rojas@ejemplo.com",   "+593 99 111 2222", prioritario = true),
    Sospechoso(2, "Marta Soto",     "marta.soto@ejemplo.com",     "+593 99 333 4444"),
    Sospechoso(3, "Luis Pérez",     "luis.perez@ejemplo.com",     "+593 99 555 6666", prioritario = true),
    Sospechoso(4, "Andrea Molina",  "andrea.molina@ejemplo.com",  "+593 99 777 8888"),
    Sospechoso(5, "Jorge Salazar",  "jorge.salazar@ejemplo.com",  "+593 99 999 0000"),
    Sospechoso(6, "Pedro Mora",     "pedro.mora@ejemplo.com",     "+593 98 111 2222"),
    Sospechoso(7, "Elena Vega",     "elena.vega@ejemplo.com",     "+593 98 333 4444", prioritario = true),
    Sospechoso(8, "Diego Paz",      "diego.paz@ejemplo.com",      "+593 98 555 6666"),
)
