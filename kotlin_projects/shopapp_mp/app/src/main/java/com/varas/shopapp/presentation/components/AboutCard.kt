package com.varas.shopapp.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varas.shopapp.BuildConfig
import com.varas.shopapp.theme.*

/** Tarjeta "Acerca de" con el autor del proyecto. */
@Composable
fun AboutCard(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Surface, RoundedCornerShape(16.dp))
            .border(1.dp, Border, RoundedCornerShape(16.dp))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("🛡️", fontSize = 40.sp)
        Spacer(Modifier.height(8.dp))
        Text(
            text       = "ShopApp MP",
            style      = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color      = Accent,
        )
        Text(
            text  = "Expedientes policiales",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text       = "Desarrollado por Hernán Varas",
            style      = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color      = TextPrimary,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text  = "API: ${BuildConfig.API_BASE_URL}",
            style = MaterialTheme.typography.bodySmall,
            color = TextFaint,
            maxLines = 1,
        )
    }
}
