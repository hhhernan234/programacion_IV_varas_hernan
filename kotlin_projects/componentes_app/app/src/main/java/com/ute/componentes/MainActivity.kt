package com.ute.componentes

// MainActivity.kt


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.ute.componentes.ui.components.EjercicioBasicoLazyColumn
import com.ute.componentes.ui.components.EjercicioBasicoScaffold
import com.ute.componentes.ui.components.Paso01_TextFieldScreen
import com.ute.componentes.ui.components.Paso02_CardScreen
import com.ute.componentes.ui.components.Paso03_LazyColumnScreen
import com.ute.componentes.ui.components.Paso04_ScaffoldScreen
import com.ute.componentes.ui.components.Paso05_NavBarScreen
import com.ute.componentes.ui.components.Paso06_DialogosScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
                //EjercicioBasicoScaffold()
                //EjercicioBasicoLazyColumn()
                //MaterialTheme {
                //ConteoConBoton()
                //EjercicioBasicoTextFieldConteo()
                //EjercicioDescuento()
                // EjercicioBasicoTextField()
                //EjercicioTrapecio()
                // ◀ CAMBIA AQUÍ para probar cada paso:
                //Paso01_TextFieldScreen()
                //Paso02_CardScreen()
                //Paso03_LazyColumnScreen()
                // Paso04_ScaffoldScreen()
                //Paso05_NavBarScreen()
                Paso06_DialogosScreen()   // ← paso activo
        }
    }
}
