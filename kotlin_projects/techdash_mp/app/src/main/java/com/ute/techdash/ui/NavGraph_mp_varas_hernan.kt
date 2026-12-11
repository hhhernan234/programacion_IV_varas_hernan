package com.ute.techdash.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.ui.ajustes.PantallaAjustes
import com.ute.techdash.ui.hardware.DashboardHardware
import com.ute.techdash.ui.hardware.gps.PantallaGPS
import com.ute.techdash.ui.hardware.sensores.PantallaSensores
import com.ute.techdash.ui.expedientes.PantallaExpedientes_mp

@Composable
fun TechDashNavGraph_mp() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "dashboard") {
        composable("dashboard")   { PantallaDashboard_mp(navController) }
        composable("gps")         { PantallaGPS() }
        composable("sensores")    { PantallaSensores() }
        composable("hardware")    { DashboardHardware() }
        composable("ajustes")     { PantallaAjustes() }
        composable("expedientes") { PantallaExpedientes_mp() }
    }
}
