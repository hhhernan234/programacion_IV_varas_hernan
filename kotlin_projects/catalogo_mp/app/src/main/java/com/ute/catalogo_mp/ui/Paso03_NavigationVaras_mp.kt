package com.ute.catalogo_mp.ui

// ui/Paso03_Navigation.kt

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.*
import androidx.navigation.compose.*
import com.ute.catalogo_mp.viewmodel.ExpedientesViewModelVarasPaso2

// ── Definición de rutas ──────────────────────────────────────────────────────
sealed class Ruta(val path: String) {
    object Lista   : Ruta("expedientes")
    object Detalle : Ruta("expedientes/{id}") {
        // Función helper que genera la ruta con el id real
        fun conId(id: Int) = "expedientes/$id"
    }
    object Perfil  : Ruta("perfil")
    object Categoria  : Ruta("categoria")
}

// Modelo del ítem de NavigationBar — separar datos de presentación
data class ItemNav(
    val ruta:          Ruta,
    val etiqueta:      String,
    val iconoActivo:   ImageVector,
    val iconoInactivo: ImageVector
)

// ── Composable raíz del paso 3 ───────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Paso03_NavigationScreenVaras() {
    // rememberNavController crea el controlador atado a este composable
    val navController = rememberNavController()

    // currentBackStackEntryAsState: State que se actualiza en cada navegación
    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual     = backStackEntry?.destination?.route

    val itemsNav = listOf(
        ItemNav(Ruta.Lista,  "Expedientes", Icons.Filled.Inventory,    Icons.Outlined.Inventory),
        ItemNav(Ruta.Perfil, "Perfil",    Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle),
        ItemNav(Ruta.Categoria, "Delitos", Icons.Filled.Category,      Icons.Outlined.Category),
    )

    // Solo mostramos la NavigationBar en pantallas de nivel raíz
    val rutasConBar = listOf(Ruta.Lista.path, Ruta.Perfil.path, Ruta.Categoria.path)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    // El título cambia según la ruta actual
                    Text(
                        when (rutaActual) {
                            Ruta.Lista.path   -> "Expedientes policiales"
                            Ruta.Perfil.path  -> "Perfil"
                            Ruta.Categoria.path -> "Delitos"
                            else              -> "Detalle"
                        },
                        fontWeight = FontWeight.Bold
                    )
                },
                // Botón atrás — solo en pantallas de detalle
                navigationIcon = {
                    if (rutaActual !in rutasConBar) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, "Volver")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            // NavigationBar visible solo en pantallas raíz
            if (rutaActual in rutasConBar) {
                NavigationBar {
                    itemsNav.forEach { item ->
                        val sel = rutaActual == item.ruta.path
                        NavigationBarItem(
                            selected = sel,
                            onClick  = {
                                navController.navigate(item.ruta.path) {
                                    // Evita acumular la misma pantalla en el stack
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState    = true
                                }
                            },
                            icon  = {
                                Icon(if (sel) item.iconoActivo else item.iconoInactivo,
                                    item.etiqueta)
                            },
                            label = { Text(item.etiqueta) }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        // NavHost define el grafo completo de navegación
        NavHost(
            navController    = navController,
            startDestination = Ruta.Lista.path,
            modifier         = Modifier.padding(paddingValues)
        ) {
            // ── Ruta: lista de expedientes ───────────────────────────────────
            composable(Ruta.Lista.path) {
                // El ViewModel se comparte si se instancia con viewModel()
                // desde el mismo scope — aquí lo pasamos como parámetro
                val vm: ExpedientesViewModelVarasPaso2 = viewModel()
                val uiState  by vm.uiState.collectAsStateWithLifecycle()
                val busqueda by vm.busqueda.collectAsStateWithLifecycle()

                ListaExpedientesContent(
                    uiState       = uiState,
                    busqueda      = busqueda,
                    onBusqueda    = { vm.actualizarBusqueda(it) },
                    onRecargar    = { vm.recargar() },
                    onVerDetalle  = { id ->
                        // Navegamos pasando el id en la ruta
                        navController.navigate(Ruta.Detalle.conId(id))
                    }
                )
            }

            // ── Ruta: detalle — recibe 'id' como argumento ─────────────────
            composable(
                route     = Ruta.Detalle.path,
                arguments = listOf(
                    navArgument("id") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                // Extraemos el argumento del back stack
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                DetalleExpedienteSimple(
                    expedienteId = id,
                    onVolver   = { navController.popBackStack() }
                )
            }

            // ── Ruta: perfil ───────────────────────────────────────────────
            composable(Ruta.Perfil.path) {
                PantallaPerfilSimple()
            }
            composable(Ruta.Categoria.path) {
                PantallaCategoria()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso03_Preview() {
    MaterialTheme { Paso03_NavigationScreenVaras() }
}