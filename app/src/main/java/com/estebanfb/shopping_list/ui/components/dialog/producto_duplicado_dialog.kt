package com.estebanfb.shopping_list.ui.components.dialog


import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun ProductoDuplicadoDialog(
    showDialog: Boolean,
    onDismiss: () -> Unit
) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { onDismiss() },
            title = { Text("Producto duplicado") },
            text = { Text("El producto ya existe en la lista") },
            confirmButton = {
                TextButton(onClick = { onDismiss() }) {
                    Text("Aceptar")
                }
            }
        )
    }
}
