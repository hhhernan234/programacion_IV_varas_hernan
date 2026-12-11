package com.ute.techdash.ui.expedientes

// ──────────────────────────────────────────────────────────────────
// Lista de expedientes con búsqueda en tiempo real, filtros por estado y prioridad.
// FAB abre un AlertDialog para crear expedientes; eliminar muestra Snackbar de deshacer.
// ItemExpediente_mp colorea la tarjeta según prioridad (gris/azul/rojo).
// ──────────────────────────────────────────────────────────────────

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ute.techdash.data.db.ExpedienteEntity_mp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaExpedientes_mp() {
    val context = LocalContext.current
    val vm: ExpedientesViewModel_mp = viewModel(factory = ExpedientesViewModel_mp.factory(context))
    val uiState     by vm.uiState.collectAsStateWithLifecycle()
    var mostrarForm by remember { mutableStateOf(false) }
    var tituloNueva by remember { mutableStateOf("") }
    var prioridadNueva by remember { mutableStateOf(1) }

    val snackbarState = remember { SnackbarHostState() }
    var ultimaEliminada by remember { mutableStateOf<ExpedienteEntity_mp?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Expedientes de Hernan Varas", fontWeight = FontWeight.Bold)
                        if (uiState.abiertos > 0) {
                            Text(
                                "${uiState.abiertos} abierto(s)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                actions = {
                    if (uiState.expedientes.any { it.cerrado }) {
                        IconButton(onClick = { vm.eliminarCerrados() }) {
                            Icon(Icons.Default.DoneAll, "Eliminar cerrados")
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarForm = true }) {
                Icon(Icons.Default.Add, "Nuevo expediente")
            }
        },
        snackbarHost = { SnackbarHost(snackbarState) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {

            // Búsqueda
            OutlinedTextField(
                value         = uiState.busqueda,
                onValueChange = { vm.setBusqueda(it) },
                placeholder   = { Text("Buscar expediente...") },
                leadingIcon   = { Icon(Icons.Default.Search, null) },
                trailingIcon  = {
                    if (uiState.busqueda.isNotEmpty())
                        IconButton(onClick = { vm.setBusqueda("") }) {
                            Icon(Icons.Default.Clear, null)
                        }
                },
                singleLine = true,
                modifier   = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            )

            // Filtros
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding        = PaddingValues(horizontal = 16.dp)
            ) {
                items(FiltroExpedientes_mp.entries) { filtro ->
                    FilterChip(
                        selected = uiState.filtro == filtro,
                        onClick  = { vm.setFiltro(filtro) },
                        label    = {
                            Text(when (filtro) {
                                FiltroExpedientes_mp.TODOS      -> "Todos"
                                FiltroExpedientes_mp.ABIERTOS -> "Abiertos"
                                FiltroExpedientes_mp.CERRADOS -> "Cerrados"
                            })
                        }
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            // Lista de expedientes
            LazyColumn(
                modifier            = Modifier.weight(1f),
                contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (uiState.expedientes.isEmpty()) {
                    item {
                        Box(
                            Modifier.fillMaxWidth().padding(top = 48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                if (uiState.busqueda.isNotEmpty())
                                    "Sin resultados para \"${uiState.busqueda}\""
                                else "¡Sin expedientes! Añade uno con el botón +",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                items(uiState.expedientes, key = { it.id }) { expediente ->
                    ItemExpediente_mp(
                        expediente        = expediente,
                        onToggle     = { vm.toggleCerrado(expediente) },
                        onEliminar   = {
                            ultimaEliminada = expediente
                            vm.eliminar(expediente)
                        }
                    )
                }
            }
        }
    }

    // Snackbar de deshacer eliminación
    LaunchedEffect(ultimaEliminada) {
        ultimaEliminada?.let { expediente ->
            val resultado = snackbarState.showSnackbar(
                message     = "\"${expediente.titulo}\" eliminada",
                actionLabel = "Deshacer",
                duration    = SnackbarDuration.Short
            )
            if (resultado == SnackbarResult.ActionPerformed) {
                vm.agregar(expediente.titulo, expediente.descripcion, expediente.prioridad)
            }
            ultimaEliminada = null
        }
    }

    // Diálogo para nueva expediente
    if (mostrarForm) {
        AlertDialog(
            onDismissRequest = { mostrarForm = false; tituloNueva = "" },
            title   = { Text("Nuevo expediente") },
            text    = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value         = tituloNueva,
                        onValueChange = { tituloNueva = it },
                        label         = { Text("Título del expediente") },
                        singleLine    = true,
                        modifier      = Modifier.fillMaxWidth()
                    )
                    Text("Prioridad", style = MaterialTheme.typography.labelMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(1 to "Baja", 2 to "Media", 3 to "Alta").forEach { (valor, label) ->
                            FilterChip(
                                selected = prioridadNueva == valor,
                                onClick  = { prioridadNueva = valor },
                                label    = { Text(label) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick  = {
                        vm.agregar(tituloNueva, prioridad = prioridadNueva)
                        tituloNueva    = ""
                        prioridadNueva = 1
                        mostrarForm    = false
                    },
                    enabled = tituloNueva.isNotBlank()
                ) { Text("Agregar") }
            },
            dismissButton = {
                OutlinedButton(onClick = { mostrarForm = false; tituloNueva = "" }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
fun ItemExpediente_mp(
    expediente:      ExpedienteEntity_mp,
    onToggle:   () -> Unit,
    onEliminar: () -> Unit
) {
    val coloresPrioridad = mapOf(
        1 to MaterialTheme.colorScheme.surfaceVariant,
        2 to MaterialTheme.colorScheme.secondaryContainer,
        3 to MaterialTheme.colorScheme.errorContainer
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors   = CardDefaults.cardColors(
            containerColor = coloresPrioridad[expediente.prioridad]
                ?: MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked         = expediente.cerrado,
                onCheckedChange = { onToggle() }
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    expediente.titulo,
                    fontWeight    = if (expediente.cerrado) FontWeight.Normal else FontWeight.SemiBold,
                    style         = MaterialTheme.typography.bodyMedium,
                    textDecoration = if (expediente.cerrado)
                        androidx.compose.ui.text.style.TextDecoration.LineThrough
                    else null,
                    color = if (expediente.cerrado)
                        MaterialTheme.colorScheme.onSurfaceVariant
                    else
                        MaterialTheme.colorScheme.onSurface
                )
                if (expediente.descripcion.isNotBlank()) {
                    Text(
                        expediente.descripcion,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            IconButton(onClick = onEliminar) {
                Icon(Icons.Default.Delete, "Eliminar",
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(20.dp))
            }
        }
    }
}