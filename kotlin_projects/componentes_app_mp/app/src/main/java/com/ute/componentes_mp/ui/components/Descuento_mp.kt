
package com.ute.componentes_mp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Función para calcular la multa con descuento (Hernán Varas)
fun calcularMulta(
    valorMulta: Double,
    infracciones: Double,
    tipoInfractor: Int
): Double {

    val subtotal = valorMulta * infracciones

    var descuento = when (tipoInfractor) {
        1 -> 0.0
        2 -> 0.05
        3 -> 0.15
        else -> return -1.0
    }

    if (subtotal > 200) {
        descuento += 0.05
    }

    return subtotal - (subtotal * descuento)
}

@Composable
fun EjercicioDescuento() {

    var valorMulta by remember { mutableStateOf("") }
    var infracciones by remember { mutableStateOf("") }
    var tipoInfractor by remember { mutableStateOf("") }

    var resultado by remember { mutableStateOf("") }
    var subtotalTexto by remember { mutableStateOf("") }
    var descuentoTexto by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            "Calculadora de multas — Detective Hernán Varas",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = valorMulta,
            onValueChange = { valorMulta = it },
            label = { Text("Valor de la multa") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = infracciones,
            onValueChange = { infracciones = it },
            label = { Text("Cantidad de infracciones") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tipoInfractor,
            onValueChange = { tipoInfractor = it },
            label = { Text("Tipo de infractor (1 Primerizo, 2 Colaborador, 3 Arrepentido)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {

                val p = valorMulta.toDoubleOrNull()
                val c = infracciones.toDoubleOrNull()
                val t = tipoInfractor.toIntOrNull()

                if (p != null && c != null && t != null &&
                    p > 0 && c > 0
                ) {

                    if (t in 1..3) {

                        val subtotal = p * c
                        val total = calcularMulta(p, c, t)
                        val descuento = subtotal - total

                        subtotalTexto = "Subtotal: $%.2f".format(subtotal)
                        descuentoTexto = "Rebaja aplicada: $%.2f".format(descuento)
                        resultado = "Multa a pagar: $%.2f".format(total)

                    } else {
                        subtotalTexto = ""
                        descuentoTexto = ""
                        resultado = "Tipo de infractor inválido. Use 1, 2 o 3."
                    }

                } else {
                    subtotalTexto = ""
                    descuentoTexto = ""
                    resultado = "Ingrese valores numéricos positivos."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular multa")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = subtotalTexto,
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = descuentoTexto,
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = resultado,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}
