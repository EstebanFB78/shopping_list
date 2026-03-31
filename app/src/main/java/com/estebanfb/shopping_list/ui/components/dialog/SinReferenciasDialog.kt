package com.estebanfb.shopping_list.ui.components.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun SinReferenciasDialog(
    showDialog: Boolean,
    tipo: String,
    onDismiss: () -> Unit
) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Sin referencias") },
            text = { 
                Text("No hay listas de referencia para el tipo '$tipo'. Primero debes crear listas manuales con precios.") 
            },
            confirmButton = {
                TextButton(onClick = onDismiss) {
                    Text("Aceptar")
                }
            }
        )
    }
}
