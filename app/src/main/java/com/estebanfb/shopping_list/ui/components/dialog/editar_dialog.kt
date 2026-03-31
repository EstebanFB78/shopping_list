package com.estebanfb.shopping_list.ui.components.dialog


import androidx.compose.material3.*
import androidx.compose.runtime.*
@Composable
fun EditarNombreDialog(
    showDialog: Boolean,
    titulo: String,              // 🔹 "Editar lista" o "Editar categoría"
    nombreActual: String,
    etiquetaCampo: String,       // 🔹 "Nuevo nombre de lista" o "Nuevo nombre de categoría"
    onNombreChange: (String) -> Unit,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { onDismiss() },
            title = { Text(titulo) },
            text = {
                TextField(
                    value = nombreActual,
                    onValueChange = onNombreChange,
                    label = { Text(etiquetaCampo) }
                )
            },
            confirmButton = {
                TextButton(onClick = { onConfirm() }) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { onDismiss() }) {
                    Text("Cancelar")
                }
            }
        )
    }
}
