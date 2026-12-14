package com.ute.techdash.notificaciones

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

// Identificadores de canales: constantes en un objeto
object CanalNotificacion {
    const val GENERAL       = "canal_general"
    const val RECORDATORIOS = "canal_recordatorios"
    const val DESCARGAS     = "canal_descargas"
    const val ALERTAS       = "canal_alertas"
}

fun crearCanalesNotificacion(context: Context) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

    val manager = context.getSystemService(
        Context.NOTIFICATION_SERVICE
    ) as NotificationManager

    val canales = listOf(
        NotificationChannel(
            CanalNotificacion.GENERAL,
            "General",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Notificaciones generales de la app"
        },

        NotificationChannel(
            CanalNotificacion.RECORDATORIOS,
            "Recordatorios",
            NotificationManager.IMPORTANCE_HIGH   // cabecera + sonido
        ).apply {
            description = "Recordatorios de tareas pendientes"
            enableVibration(true)
        },

        NotificationChannel(
            CanalNotificacion.DESCARGAS,
            "Descargas",
            NotificationManager.IMPORTANCE_LOW    // sin sonido
        ).apply {
            description = "Progreso de descargas"
        },

        NotificationChannel(
            CanalNotificacion.ALERTAS,
            "Alertas urgentes",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Alertas criticas del sistema"
            enableLights(true)
            lightColor = android.graphics.Color.RED
            enableVibration(true)
        }
    )

    canales.forEach { manager.createNotificationChannel(it) }
}

// Registrada en el manifest con android:name=".notificaciones.MiApp"
// Asi los canales se crean una sola vez al arrancar la app.
class MiApp : Application() {
    override fun onCreate() {
        super.onCreate()
        crearCanalesNotificacion(this)
    }
}
