package com.ute.techdash

import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.ui.TechDashNavGraph
import com.ute.techdash.ui.ajustes.PantallaAjustes
import com.ute.techdash.ui.hardware.DashboardHardware
import com.ute.techdash.ui.hardware.PantallaMenu
import com.ute.techdash.ui.hardware.gps.PantallaGPS
import com.ute.techdash.ui.hardware.red.BannerConectividad
import com.ute.techdash.ui.hardware.red.ConectividadRepository
import com.ute.techdash.ui.hardware.sensores.PantallaSensores
import com.ute.techdash.ui.media.MediaEjemplos
import com.ute.techdash.ui.media.PantallaStreaming
import com.ute.techdash.ui.media.PistaAudio
import com.ute.techdash.ui.media.ReproductorAudio
import com.ute.techdash.ui.media.ReproductorConManejadorErrores
import com.ute.techdash.ui.media.ReproductorVideoUrl
import com.ute.techdash.ui.multimedia.PantallaCamara
import com.ute.techdash.ui.multimedia.PantallaMultimedia
import com.ute.techdash.ui.multimedia.SelectorGaleria
import com.ute.techdash.ui.multimedia.VisorImagen
import com.ute.techdash.ui.notificaciones.PantallaConfigFCM
import com.ute.techdash.ui.notificaciones.PantallaNotificacionesLocales
import com.ute.techdash.ui.notificaciones.SolicitarPermisoNotificaciones
import com.ute.techdash.ui.permisos.PantallaConPermiso
import com.ute.techdash.ui.permisos.PantallaPermisos
import com.ute.techdash.ui.permisos.SolicitarPermisosMultiples
import com.ute.techdash.ui.tareas.PantallaTareas
import com.ute.techdash.ui.theme.TechdashTheme

/*
 * ════════════════════════════════════════════════════════════════
 *  CÓMO PROBAR: deja ACTIVO un solo bloque dentro de setContent.
 *  Comenta el que esté activo y quita los comentarios del que quieras.
 *  Los imports de arriba ya cubren todos los bloques.
 * ════════════════════════════════════════════════════════════════
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechdashTheme {

                // ───────────── PÁGINAS ANTERIORES ─────────────

                // Permisos (p16)
                //PantallaConPermiso()
                //SolicitarPermisosMultiples()
                /*PantallaPermisos(
                    onTodosConcedidos = { }
                )*/

                // Cámara y galería (p17)
                /*PantallaCamara(
                    onFotoTomada = { uri -> Log.d("TechDash", "Foto guardada: $uri") },
                    onCerrar     = {}
                )*/
                /*var uriActual by remember { mutableStateOf<Uri?>(null) }
                Column {
                    SelectorGaleria(onImagenSeleccionada = { uriActual = it })
                    uriActual?.let { VisorImagen(uri = it) }
                }*/
                //PantallaMultimedia()

                // Hardware (p18)
                //PantallaGPS()
                //PantallaSensores()
                //DashboardHardware()
                /*val contextoRed = LocalContext.current
                val repositorioRedPrueba = remember { ConectividadRepository(contextoRed) }
                Column {
                    BannerConectividad(repositorioRedPrueba)
                    PantallaSensores()
                }*/

                // Almacenamiento local (p19)
                //PantallaAjustes()
                //PantallaTareas()

                // Notificaciones (p20)
                //PantallaNotificacionesLocales()
                //PantallaConfigFCM()
                /*SolicitarPermisoNotificaciones(
                    onResultado = { concedido -> Log.d("TechDash", "Permiso notificaciones: $concedido") }
                )*/

                // ───────────── PÁGINA 21: AUDIO Y VIDEO STREAMING ─────────────

                // Checkpoint 1 — primer video en streaming
                /*ReproductorVideoUrl(
                    url      = MediaEjemplos.VIDEO_MP4,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                )*/

                // Prueba esto, Reto 1 — cambio dinámico de fuente (MP4 <-> HLS)
                /*var urlActual by remember { mutableStateOf(MediaEjemplos.VIDEO_MP4) }
                Column {
                    ReproductorVideoUrl(
                        url      = urlActual,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                    )
                    Row(
                        Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(onClick = { urlActual = MediaEjemplos.VIDEO_MP4 }) { Text("MP4") }
                        Button(onClick = { urlActual = MediaEjemplos.VIDEO_HLS }) { Text("HLS") }
                    }
                }*/

                // Checkpoint 2 — reproductor de audio con playlist
                /*val miPlaylist = remember {
                    listOf(
                        PistaAudio(1, "Song 1", "SoundHelix", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"),
                        PistaAudio(2, "Song 2", "SoundHelix", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"),
                        PistaAudio(3, "Song 3", "SoundHelix", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3")
                    )
                }
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    ReproductorAudio(playlist = miPlaylist)
                }*/

                // Manejo de errores (URL inválida para ver el mensaje + botón Reintentar)
                /*ReproductorConManejadorErrores(url = "https://example.com/no-existe.mp4")*/

                // Parte 4 — pantalla completa de streaming (pestañas Video / Audio)
                //PantallaStreaming()

                // Checkpoint final — TechDash completo con NavGraph (dashboard + streaming)
                TechDashNavGraph()

                // Variante del tutorial: NavGraph envuelto con el banner de conectividad
                /*val contexto = LocalContext.current
                val repositorioRed = remember { ConectividadRepository(contexto) }
                Column {
                    BannerConectividad(repositorioRed)
                    TechDashNavGraph()
                }*/
            }
        }
    }
}