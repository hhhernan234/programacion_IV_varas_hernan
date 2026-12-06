package com.ute.catalogo_mp.ui

// ui/Paso01_ViewModel.kt

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ute.catalogo_mp.viewmodel.ExpedientesViewModel

@Composable
fun Paso01_ViewModelScreen(
    // viewModel() crea o recupera el ViewModel del mismo ciclo de vida
    // Si el ViewModel ya existe (ej: tras rotar), devuelve el mismo
    vm: ExpedientesViewModel = viewModel()
) {
    // collectAsStateWithLifecycle: observa el StateFlow y recompone cuando cambia
    // Pausa la recolección cuando la UI no está activa (ahorra batería)
    val expedientes by vm.expedientes.collectAsStateWithLifecycle()
    val busqueda  by vm.busqueda.collectAsStateWithLifecycle()
    val cargando  by vm.cargando.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            "Paso 1 · ViewModel + StateFlow",
            style    = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(16.dp)
        )

        // El composable NO llama a la lógica directamente
        // Solo delega al ViewModel: vm.actualizarBusqueda(it)
        OutlinedTextField(
            value         = busqueda,
            onValueChange = { vm.actualizarBusqueda(it) },
            placeholder   = { Text("Buscar expediente...") },
            leadingIcon   = { Icon(Icons.Default.Search, null) },
            trailingIcon  = {
                if (busqueda.isNotEmpty())
                    IconButton(onClick = { vm.actualizarBusqueda("") }) {
                        Icon(Icons.Default.Clear, "Limpiar")
                    }
            },
            singleLine = true,
            modifier   = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )

        // Loading state — mientras carga mostramos indicador
        if (cargando) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        // Contador de resultados — derivado del StateFlow
        Text(
            "${expedientes.size} expediente(s)",
            style    = MaterialTheme.typography.labelSmall,
            color    = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )

        LazyColumn(
            contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(expedientes, key = { it.id }) { expediente ->
                TarjetaExpedienteSimpleVaras(expediente = expediente)
            }
        }
    }
}

// Composable puro — recibe datos, no accede al ViewModel directamente
// Esto facilita el testing y la reutilización

@Preview(showBackground = true)
@Composable
fun Paso01_Preview() {
    MaterialTheme { Paso01_ViewModelScreen() }
}