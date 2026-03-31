package com.estebanfb.shopping_list.ui.components.dialog

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.estebanfb.shopping_list.utils.validarNumero
@Composable
fun LoadWalletDialog(
    showDialog: Boolean,
    balanceActual: Double,
    onDismiss: () -> Unit,
    onConfirm: (Double) -> Unit
) {
    val balanceFormateado = remember(balanceActual) {
        if (balanceActual > 0) String.format("%.2f", balanceActual) else ""
    }

    var monto by remember { mutableStateOf("") }

    LaunchedEffect(showDialog) {
        if (showDialog) {
            monto = balanceFormateado
        }
    }

    val esValido = monto.replace(",", ".").toDoubleOrNull() != null

    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = {
                Text(
                    text = "Saldo disponible",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // 💰 Saldo actual destacado
                    if (balanceActual > 0) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "Saldo actual",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = "$${String.format("%.2f", balanceActual)}",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }

                    // ✏️ Input principal
                    OutlinedTextField(
                        value = monto,
                        onValueChange = { monto = validarNumero(it) },
                        label = { Text("Nuevo saldo") },
                        prefix = { Text("$") },
                        placeholder = { Text("0.00") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        textStyle = MaterialTheme.typography.headlineSmall,
                        isError = !esValido && monto.isNotEmpty(),
                        supportingText = {
                            if (!esValido && monto.isNotEmpty()) {
                                Text("Ingresá un número válido")
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    // ⚡ Chips rápidos
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                    ) {
                        listOf(1000, 5000, 10000, 500000).forEach { valor ->
                            AssistChip(
                                onClick = { monto = valor.toString() },
                                label = { Text("$$valor") }
                            )
                        }
                    }
                }
            },

            // ✅ Botón principal más claro
            confirmButton = {
                Button(
                    onClick = {
                        val valor = monto.replace(",", ".").toDoubleOrNull() ?: 0.0
                        onConfirm(valor)
                        onDismiss()
                    },
                    enabled = esValido,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Actualizar saldo")
                }
            },

            dismissButton = {
                TextButton(onClick = onDismiss) {
                    Text("Cancelar")
                }
            }
        )
    }
}