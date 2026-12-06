package com.ute.componentes_mp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.remember
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Ejercicio básico: Scaffold mínimo con TopAppBar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjercicioBasicoScaffold() {
    var nota1 by remember { mutableStateOf("") }
    var nota2 by remember { mutableStateOf("") }
    val promedio = ((nota1.toDoubleOrNull() ?: 0.0) + (nota2.toDoubleOrNull() ?: 0.0)) / 2

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Promedio de pruebas · Hernán Varas") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)   // obligatorio, ya en este ejemplo simple
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(nota1, { nota1 = it }, label = { Text("Prueba 1") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            OutlinedTextField(nota2, { nota2 = it }, label = { Text("Prueba 2") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            Text(if (promedio >= 7.0) "Caso sólido ✓ (${"%.2f".format(promedio)})"
            else "Faltan pruebas ✗ (${"%.2f".format(promedio)})")
        }
    }
}