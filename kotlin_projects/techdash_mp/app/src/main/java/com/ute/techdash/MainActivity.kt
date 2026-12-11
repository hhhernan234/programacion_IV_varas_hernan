package com.ute.techdash

import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.ute.techdash.ui.permisos.PantallaConPermiso
import com.ute.techdash.ui.permisos.PantallaPermisos
import com.ute.techdash.ui.permisos.SolicitarPermisosMultiples
import com.ute.techdash.ui.theme.TechdashTheme
import com.ute.techdash.ui.multimedia.PantallaCamara
import com.ute.techdash.ui.multimedia.SelectorGaleria
import com.ute.techdash.ui.multimedia.VisorImagen


import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.ui.hardware.DashboardHardware
import com.ute.techdash.ui.hardware.PantallaMenu
import com.ute.techdash.ui.hardware.gps.PantallaGPS
import com.ute.techdash.ui.hardware.red.BannerConectividad
import com.ute.techdash.ui.hardware.red.ConectividadRepository
import com.ute.techdash.ui.hardware.sensores.PantallaSensores
import com.ute.techdash.ui.multimedia.PantallaMultimedia



import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ute.techdash.ui.TechDashNavGraph_mp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechdashTheme {
                //PantallaConPermiso()
                //SolicitarPermisosMultiples()
                /*PantallaPermisos (
                    onTodosConcedidos = { /* en páginas siguientes aquí irá navController.navigate("dashboard") */ }
                )*/
                /*PantallaCamara(
                    onFotoTomada = { uri -> Log.d("TechDash", "Foto guardada: $uri") },
                    onCerrar     = {}
                )*/
                /*var uriActual by remember { mutableStateOf<Uri?>(null) }
                Column {
                    SelectorGaleria(onImagenSeleccionada = { uriActual = it })
                    uriActual?.let { VisorImagen(uri = it) }
                }*/
                /*PantallaMultimedia()*/
                /*PantallaGPS()*/
                //PantallaSensores()
                /*val context = LocalContext.current
                val repositorioRed = remember { ConectividadRepository(context) }
                Column {
                    BannerConectividad(repositorioRed)
                    PantallaSensores()*/
                /*val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "menu") {
                    composable("menu")      { PantallaMenu(navController) }
                    composable("gps")       { PantallaGPS() }
                    composable("sensores")  { PantallaSensores() }
                    composable("dashboard") { DashboardHardware() }*/
                TechDashNavGraph_mp()

            }
        }
    }
}