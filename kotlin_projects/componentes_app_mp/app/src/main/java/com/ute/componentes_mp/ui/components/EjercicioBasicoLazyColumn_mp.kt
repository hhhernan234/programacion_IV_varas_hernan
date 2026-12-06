package com.ute.componentes_mp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp

// Ejercicio básico: lista de expedientes, abierto (par) o cerrado (impar) — Hernán Varas
@Composable
fun EjercicioBasicoLazyColumn() {
    val numeros = (1..20).toList()

    LazyColumn(
        contentPadding      = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(numeros) { numero ->
            // Condicional simple por cada elemento de la lista
            val esPar = numero % 2 == 0
            Text(
                text  = "Expediente #$numero → ${if (esPar) "Abierto (par)" else "Cerrado (impar)"}",
                color = if (esPar) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.error
            )
        }
    }
}