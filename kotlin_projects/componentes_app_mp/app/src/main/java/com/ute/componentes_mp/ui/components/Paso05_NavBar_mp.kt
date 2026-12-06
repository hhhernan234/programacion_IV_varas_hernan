package com.ute.componentes_mp.ui.components


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ute.componentes_mp.models.Sospechoso
import com.ute.componentes_mp.models.sospechososDeMuestra

// Modelo del destino de navegación
// Separar datos de presentación es buena práctica (SRP)
data class DestinoNav(
    val ruta:          String,
    val etiqueta:      String,
    val iconoActivo:   ImageVector,
    val iconoInactivo: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Paso05_NavBarScreen() {
    var destinoActual by remember { mutableStateOf("sospechosos") }
    var sospechosos     by remember { mutableStateOf(sospechososDeMuestra) }

    val destinos = listOf(
        DestinoNav("sospechosos", "Sospechosos", Icons.Filled.People,       Icons.Outlined.People),
        DestinoNav("prioritarios", "Prioritarios", Icons.Filled.Favorite,     Icons.Outlined.FavoriteBorder),
        DestinoNav("perfil",    "Perfil",    Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expedientes · Hernán Varas", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },

        // ── NavigationBar ──────────────────────────────────────────────────
        bottomBar = {
            NavigationBar {
                destinos.forEach { destino ->
                    val seleccionado = destinoActual == destino.ruta
                    NavigationBarItem(
                        selected = seleccionado,
                        onClick  = { destinoActual = destino.ruta },
                        icon     = {
                            // Convención M3: relleno = activo, contorno = inactivo
                            Icon(
                                imageVector        = if (seleccionado) destino.iconoActivo
                                else destino.iconoInactivo,
                                contentDescription = destino.etiqueta
                            )
                        },
                        label = { Text(destino.etiqueta) }
                    )
                }
            }
        },

        floatingActionButton = {
            // FAB solo visible en la pestaña de sospechosos
            if (destinoActual == "sospechosos") {
                FloatingActionButton(onClick = { /* Paso 6 */ }) {
                    Icon(Icons.Default.PersonAdd, "Nuevo sospechoso")
                }
            }
        }

    ) { paddingValues ->
        // when actúa como router simple — en pág. 13 usaremos NavHost
        when (destinoActual) {
            "sospechosos" -> PantallaSospechososContent(
                sospechosos  = sospechosos,
                onPrioritario = { id ->
                    sospechosos = sospechosos.map { c ->
                        if (c.id == id) c.copy(prioritario = !c.prioritario) else c
                    }
                },
                modifier   = Modifier.padding(paddingValues)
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
}

// ── Contenido de cada pestaña ────────────────────────────────────────────────

@Composable
private fun PantallaSospechososContent(
    sospechosos:  List<Sospechoso>,
    onPrioritario: (Int) -> Unit,
    modifier:   Modifier = Modifier
) {
    LazyColumn(
        modifier            = modifier,
        contentPadding      = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(sospechosos, key = { it.id }) { sospechoso ->
            TarjetaSospechoso(
                sospechoso   = sospechoso,
                onPrioritario = { onPrioritario(sospechoso.id) }
            )
        }
        item { Spacer(Modifier.height(80.dp)) }
    }
}

@Composable
fun PantallaPrioritariosContent(
    prioritarios: List<Sospechoso>,
    modifier:  Modifier = Modifier
) {
    if (prioritarios.isEmpty()) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.FavoriteBorder, null,
                    Modifier.size(56.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(12.dp))
                Text("Sin prioritarios aún",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Toca el corazón en un sospechoso",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    } else {
        LazyColumn(
            modifier            = modifier,
            contentPadding      = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(prioritarios, key = { it.id }) { sospechoso ->
                TarjetaSospechoso(sospechoso = sospechoso)
            }
        }
    }
}

@Composable
fun PantallaPerfilContent(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.AccountCircle, null, Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(12.dp))
            Text("Mi Perfil", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold)
            Text("Detective Hernán Varas — Investigación criminal",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso05_Preview() {
    MaterialTheme { Paso05_NavBarScreen() }
}