// MainActivity_mp.kt
package com.ute.catalogo_mp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.ute.catalogo_mp.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                // ◀ CAMBIA AQUÍ para probar cada paso:
                //Paso01_ViewModelScreen()
                //Paso02_UiStateScreen()
                Paso03_NavigationScreenVaras()
                // Paso04_DetalleScreen()  ← solo para preview, la nav lo llama
                // Paso05_RetrofitScreen()
                // Paso06_CompletoScreen()   // ← paso activo
            }
        }
    }
}