package com.ute.techdash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
// import com.ute.techdash.ui.TechDashNavGraph   // ← descomenta para volver al dashboard completo
import com.ute.techdash.ui.media.MediaEjemplos
import com.ute.techdash.ui.media.ReproductorVideoUrl
import com.ute.techdash.ui.theme.TechdashTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechdashTheme {
                PantallaVideos()

                // Para volver al dashboard completo: comenta PantallaVideos()
                // y descomenta la siguiente línea (y el import de arriba).
                // TechDashNavGraph()
            }
        }
    }
}

@Composable
fun PantallaVideos() {
    // Lista de videos: nombre to URL. Agrega los tuyos aquí.
    val videos = remember {
        listOf(
            "Big Buck Bunny (ExoPlayer)" to "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4",
            "Big Buck Bunny (Blender)" to "https://download.blender.org/peach/bigbuckbunny_movies/BigBuckBunny_320x180.mp4",
            "Flower (MDN)" to "https://interactive-examples.mdn.mozilla.net/media/cc0-videos/flower.mp4",
            "Big Buck Bunny (W3Schools)" to "https://www.w3schools.com/html/mov_bbb.mp4",
            "BipBop (HLS de Apple)" to "https://devstreaming-cdn.apple.com/videos/streaming/examples/bipbop_4x3/bipbop_4x3_variant.m3u8"
        )
    }
    var videoActual by remember { mutableStateOf(videos[0]) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // El reproductor se recrea solo cuando cambia la URL
            ReproductorVideoUrl(
                url = videoActual.second,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
            )

            Column(Modifier.padding(16.dp)) {
                Text(
                    videoActual.first,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    videoActual.second,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )

                Spacer(Modifier.height(16.dp))

                Text(
                    "Elige un video",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    videos.forEach { video ->
                        FilterChip(
                            selected = video == videoActual,
                            onClick = { videoActual = video },
                            label = { Text(video.first) }
                        )
                    }
                }
            }
        }
    }
}