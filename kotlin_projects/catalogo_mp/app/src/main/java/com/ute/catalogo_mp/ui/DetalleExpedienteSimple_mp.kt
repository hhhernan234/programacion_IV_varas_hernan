package com.ute.catalogo_mp.ui

// ui/Paso03_Navigation.kt

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun DetalleExpedienteSimple(expedienteId: Int, onVolver: () -> Unit) {
    // En el Paso 4 esto vendrá de un DetalleViewModel
    val expediente = com.ute.catalogo_mp.model.expedientesDeMuestra
        .find { it.id == expedienteId }

    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        if (expediente == null) {
            Text("Expediente #$expedienteId no encontrado")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(expediente.caso, style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold)
                Text("Delito: ${expediente.delito}")
                Text("Recompensa: $${"%.2f".format(expediente.recompensa)}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary)
                Text("Evidencias: ${expediente.evidencias}")
                Text("Detective asignado: ${expediente.detective}")
                OutlinedButton(onClick = onVolver, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.ArrowBack, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Volver a los expedientes")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetalleExpedienteSimple_Preview() {
    MaterialTheme { Paso03_NavigationScreenVaras() }
}