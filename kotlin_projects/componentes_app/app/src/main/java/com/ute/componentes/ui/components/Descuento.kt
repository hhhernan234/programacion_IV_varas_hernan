
package com.ute.componentes.ui.components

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

// Funcion para calcular la compra
fun calcularCompra(
    precio: Double,
    cantidad: Double,
    tipoCliente: Int
): Double {

    val subtotal = precio * cantidad

    var descuento = when (tipoCliente) {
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

    var precio by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var tipoCliente by remember { mutableStateOf("") }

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
            "Calculadora de descuentos",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text("Precio del producto") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = cantidad,
            onValueChange = { cantidad = it },
            label = { Text("Cantidad") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tipoCliente,
            onValueChange = { tipoCliente = it },
            label = { Text("Tipo de cliente (1 Normal, 2 Frecuente, 3 VIP)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {

                val p = precio.toDoubleOrNull()
                val c = cantidad.toDoubleOrNull()
                val t = tipoCliente.toIntOrNull()

                if (p != null && c != null && t != null &&
                    p > 0 && c > 0
                ) {

                    if (t in 1..3) {

                        val subtotal = p * c
                        val total = calcularCompra(p, c, t)
                        val descuento = subtotal - total

                        subtotalTexto = "Subtotal: $%.2f".format(subtotal)
                        descuentoTexto = "Descuento aplicado: $%.2f".format(descuento)
                        resultado = "Total a pagar: $%.2f".format(total)

                    } else {
                        subtotalTexto = ""
                        descuentoTexto = ""
                        resultado = "Tipo de cliente inválido. Use 1, 2 o 3."
                    }

                } else {
                    subtotalTexto = ""
                    descuentoTexto = ""
                    resultado = "Ingrese valores numéricos positivos."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular compra")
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
