package com.ute.componentes_mp.ui.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.ute.componentes_mp.models.Sospechoso
import com.ute.componentes_mp.models.sospechososDeMuestra

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Paso06_DialogosScreen() {
    var sospechosos        by remember { mutableStateOf(sospechososDeMuestra) }
    var busqueda         by remember { mutableStateOf("") }
    var filtro           by remember { mutableStateOf("Todos") }
    var destinoActual    by remember { mutableStateOf("sospechosos") }

    // Estado de los diálogos — cada booleano controla visibilidad de un dialog
    var mostrarNuevo     by remember { mutableStateOf(false) }
    var sospechosoAEliminar by remember { mutableStateOf<Sospechoso?>(null) }

    // Snackbar: un String nullable — null = nada que mostrar
    var mensajeSnack     by remember { mutableStateOf<String?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    // LaunchedEffect: ejecuta el bloque cada vez que 'mensajeSnack' cambia
    // Es una coroutine — showSnackbar() suspende hasta que el snackbar desaparece
    LaunchedEffect(mensajeSnack) {
        mensajeSnack?.let {
            snackbarHostState.showSnackbar(it)
            mensajeSnack = null
        }
    }

    val sospechososFiltrados = sospechosos
        .filter { c -> if (filtro == "Prioritarios") c.prioritario else true }
        .filter { c -> busqueda.isBlank() || c.nombre.contains(busqueda, ignoreCase = true) }

    val destinos = listOf(
        DestinoNav("sospechosos", "Sospechosos", Icons.Filled.People,       Icons.Outlined.People),
        DestinoNav("prioritarios", "Prioritarios", Icons.Filled.Favorite,     Icons.Outlined.FavoriteBorder),
        DestinoNav("perfil",    "Perfil",    Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Expedientes (${sospechosos.size}) · Hernán Varas", fontWeight = FontWeight.Bold)
                },
                actions = {
                    IconButton(onClick = {
                        filtro = if (filtro == "Prioritarios") "Todos" else "Prioritarios"
                    }) {
                        Icon(
                            imageVector = if (filtro == "Prioritarios")
                                Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Filtrar prioritarios",
                            tint = if (filtro == "Prioritarios")
                                MaterialTheme.colorScheme.error
                            else
                                MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                destinos.forEach { destino ->
                    val sel = destinoActual == destino.ruta
                    NavigationBarItem(
                        selected = sel,
                        onClick  = { destinoActual = destino.ruta },
                        icon     = {
                            Icon(if (sel) destino.iconoActivo else destino.iconoInactivo,
                                destino.etiqueta)
                        },
                        label = { Text(destino.etiqueta) }
                    )
                }
            }
        },
        floatingActionButton = {
            if (destinoActual == "sospechosos") {
                FloatingActionButton(onClick = { mostrarNuevo = true }) {
                    Icon(Icons.Default.PersonAdd, "Nuevo sospechoso")
                }
            }
        },
        // snackbarHost conecta el SnackbarHostState con el Scaffold
        snackbarHost = { SnackbarHost(snackbarHostState) }

    ) { paddingValues ->
        when (destinoActual) {
            "sospechosos" -> ContenidoSospechosos(
                sospechosos    = sospechososFiltrados,
                busqueda     = busqueda,
                filtro       = filtro,
                onBusqueda   = { busqueda = it },
                onFiltro     = { filtro = it },
                onPrioritario   = { id ->
                    sospechosos = sospechosos.map { c ->
                        if (c.id == id) c.copy(prioritario = !c.prioritario) else c
                    }
                },
                onLlamar     = { nombre -> mensajeSnack = "📞 Llamando a $nombre..." },
                onEliminar   = { sospechoso -> sospechosoAEliminar = sospechoso },
                modifier     = Modifier.padding(paddingValues)
            )
            "prioritarios" -> PantallaPrioritariosContent(
                prioritarios = sospechosos.filter { it.prioritario },
                modifier  = Modifier.padding(paddingValues)
            )
            "perfil"    -> PantallaPerfilContent(
                modifier  = Modifier.padding(paddingValues)
            )
        }
    }

    // ── Diálogo 1: Nuevo sospechoso (Dialog personalizado) ────────────────────
    // Usamos Dialog (no AlertDialog) para tener control total del contenido
    if (mostrarNuevo) {
        DialogNuevoSospechoso(
            onDismiss = { mostrarNuevo = false },
            onGuardar = { nuevo ->
                sospechosos    = sospechosos + nuevo
                mostrarNuevo = false
                mensajeSnack = "✅ ${nuevo.nombre} agregado"
            }
        )
    }

    // ── Diálogo 2: Confirmar eliminación (AlertDialog estándar) ─────────────
    // sospechosoAEliminar != null → mostrar dialog; null → ocultarlo
    sospechosoAEliminar?.let { sospechoso ->
        AlertDialog(
            onDismissRequest = { sospechosoAEliminar = null },
            icon    = {
                Icon(Icons.Default.Warning, null,
                    tint = MaterialTheme.colorScheme.error)
            },
            title   = { Text("Eliminar del expediente") },
            text    = {
                Text("¿Seguro que quieres eliminar a ${sospechoso.nombre}? " +
                        "Esta acción no se puede deshacer.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        sospechosos         = sospechosos.filter { it.id != sospechoso.id }
                        mensajeSnack      = "🗑 ${sospechoso.nombre} eliminado"
                        sospechosoAEliminar = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) { Text("Eliminar") }
            },
            dismissButton = {
                OutlinedButton(onClick = { sospechosoAEliminar = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

// ── Contenido de la pestaña Sospechosos ───────────────────────────────────────

@Composable
private fun ContenidoSospechosos(
    sospechosos:  List<Sospechoso>,
    busqueda:   String,
    filtro:     String,
    onBusqueda: (String) -> Unit,
    onFiltro:   (String) -> Unit,
    onPrioritario: (Int) -> Unit,
    onLlamar:   (String) -> Unit,
    onEliminar: (Sospechoso) -> Unit,
    modifier:   Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        OutlinedTextField(
            value         = busqueda,
            onValueChange = onBusqueda,
            placeholder   = { Text("Buscar sospechoso...") },
            leadingIcon   = { Icon(Icons.Default.Search, null) },
            trailingIcon  = {
                if (busqueda.isNotEmpty())
                    IconButton(onClick = { onBusqueda("") }) {
                        Icon(Icons.Default.Clear, "Limpiar")
                    }
            },
            singleLine = true,
            modifier   = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding        = PaddingValues(horizontal = 16.dp)
        ) {
            items(listOf("Todos", "Prioritarios")) { opcion ->
                FilterChip(
                    selected    = filtro == opcion,
                    onClick     = { onFiltro(opcion) },
                    label       = { Text(opcion) },
                    leadingIcon = if (filtro == opcion) {{
                        Icon(Icons.Default.Check, null,
                            Modifier.size(FilterChipDefaults.IconSize))
                    }} else null
                )
            }
        }

        Spacer(Modifier.height(4.dp))

        if (sospechosos.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.SearchOff, null, Modifier.size(56.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(8.dp))
                    Text("Sin resultados",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        } else {
            LazyColumn(
                contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Text("${sospechosos.size} sospechoso(s)",
                        style    = MaterialTheme.typography.labelSmall,
                        color    = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 4.dp))
                }
                items(sospechosos, key = { it.id }) { sospechoso ->
                    // TarjetaSospechoso ahora con TODOS los callbacks conectados
                    TarjetaSospechosoCompleta(
                        sospechoso   = sospechoso,
                        onPrioritario = { onPrioritario(sospechoso.id) },
                        onLlamar   = { onLlamar(sospechoso.nombre) },
                        onEliminar = { onEliminar(sospechoso) }
                    )
                }
                item { Spacer(Modifier.height(100.dp)) }
            }
        }
    }
}

// TarjetaSospechoso extendida con botón de eliminar
@Composable
private fun TarjetaSospechosoCompleta(
    sospechoso:  Sospechoso,
    onPrioritario: () -> Unit,
    onLlamar:  () -> Unit,
    onEliminar: () -> Unit
) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier          = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    sospechoso.nombre.first().uppercase(),
                    style      = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color      = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(sospechoso.nombre, fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.titleSmall)
                Text(sospechoso.email,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(sospechoso.telefono,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            IconButton(onClick = onPrioritario) {
                Icon(
                    if (sospechoso.prioritario) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    null,
                    tint = if (sospechoso.prioritario) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onLlamar) {
                Icon(Icons.Default.Phone, null,
                    tint = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = onEliminar) {
                Icon(Icons.Default.Delete, null,
                    tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}

// ── Diálogo personalizado: formulario de nuevo sospechoso ──────────────────────
@Composable
private fun DialogNuevoSospechoso(
    onDismiss: () -> Unit,
    onGuardar: (Sospechoso) -> Unit
) {
    var nombre   by remember { mutableStateOf("") }
    var email    by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }

    val nombreValido   = nombre.trim().length >= 2
    val emailValido    = email.contains("@") && email.contains(".")
    val telefonoValido = telefono.length >= 7
    val valido         = nombreValido && emailValido && telefonoValido

    // Dialog (no AlertDialog) → contenido completamente personalizado
    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier            = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Nuevo sospechoso",
                    style      = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold)

                OutlinedTextField(
                    value           = nombre,
                    onValueChange   = { nombre = it },
                    label           = { Text("Nombre") },
                    leadingIcon     = { Icon(Icons.Default.Person, null) },
                    isError         = nombre.isNotEmpty() && !nombreValido,
                    singleLine      = true,
                    modifier        = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )

                OutlinedTextField(
                    value           = email,
                    onValueChange   = { email = it },
                    label           = { Text("Email") },
                    leadingIcon     = { Icon(Icons.Default.Email, null) },
                    isError         = email.isNotEmpty() && !emailValido,
                    singleLine      = true,
                    modifier        = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction    = ImeAction.Next
                    )
                )

                OutlinedTextField(
                    value           = telefono,
                    onValueChange   = { telefono = it },
                    label           = { Text("Teléfono") },
                    leadingIcon     = { Icon(Icons.Default.Phone, null) },
                    isError         = telefono.isNotEmpty() && !telefonoValido,
                    singleLine      = true,
                    modifier        = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone,
                        imeAction    = ImeAction.Done
                    )
                )

                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick  = {
                            onGuardar(
                                Sospechoso(
                                    id       = System.currentTimeMillis().toInt(),
                                    nombre   = nombre.trim(),
                                    email    = email.trim(),
                                    telefono = telefono.trim()
                                )
                            )
                        },
                        enabled  = valido
                    ) { Text("Guardar") }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso06_Preview() {
    MaterialTheme { Paso06_DialogosScreen() }
}