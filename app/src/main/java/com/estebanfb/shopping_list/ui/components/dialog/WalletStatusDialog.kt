// C:/flutter/shopping_list/app/src/main/java/com/estebanfb/shopping_list/ui/components/dialog/WalletStatusDialog.kt
package com.estebanfb.shopping_list.ui.components.dialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.estebanfb.shopping_list.ui.components.WalletRow.WalletRow

@Composable
fun WalletStatusDialog(
    showDialog: Boolean,
    dineroCargado: Double,
    dineroGastado: Double,
    onDismiss: () -> Unit
) {
    val balanceActual = dineroCargado - dineroGastado

    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = {
                Text(
                    text = "Resumen de billetera",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    // 💰 BALANCE PRINCIPAL (protagonista)
                    Surface(
                        color = if (balanceActual >= 0)
                            MaterialTheme.colorScheme.primaryContainer
                        else
                            MaterialTheme.colorScheme.errorContainer,
                        shape = MaterialTheme.shapes.large
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Balance actual",
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (balanceActual >= 0)
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                else
                                    MaterialTheme.colorScheme.onErrorContainer
                            )

                            Text(
                                text = "$${String.format("%.2f", balanceActual)}",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (balanceActual >= 0)
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                else
                                    MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }

                    // 📊 DETALLE (tipo lista)
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        WalletRow(
                            label = "Dinero cargado",
                            value = dineroCargado,
                            color = MaterialTheme.colorScheme.primary
                        )

                        WalletRow(
                            label = "Dinero gastado",
                            value = dineroGastado,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Entendido")
                }
            }
        )
    }
}