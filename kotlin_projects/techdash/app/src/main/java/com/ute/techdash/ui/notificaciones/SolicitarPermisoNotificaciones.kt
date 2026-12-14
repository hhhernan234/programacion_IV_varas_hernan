package com.ute.techdash.ui.notificaciones

import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

// OPCIONAL: pide el permiso automaticamente al abrir una pantalla.
// PantallaNotificacionesLocales ya tiene su propio boton "Conceder", asi que no es obligatorio usarlo.
@Composable
fun SolicitarPermisoNotificaciones(onResultado: (Boolean) -> Unit) {
    val context = LocalContext.current

    // En Android menor a 13 el permiso no existe: se concede automaticamente
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
        LaunchedEffect(Unit) { onResultado(true) }
        return
    }

    val tienePermiso = remember {
        ContextCompat.checkSelfPermission(
            context,
            android.Manifest.permission.POST_NOTIFICATIONS
        ) == PackageManager.PERMISSION_GRANTED
    }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { onResultado(it) }

    LaunchedEffect(Unit) {
        if (!tienePermiso) {
            launcher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        } else {
            onResultado(true)
        }
    }
}
