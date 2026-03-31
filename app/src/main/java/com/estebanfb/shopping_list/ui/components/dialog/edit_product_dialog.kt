package com.estebanfb.shopping_list.ui.components.dialog

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import com.estebanfb.shopping_list.utils.validarCantidad

@Composable
fun EditarProductoDialog(
    showDialog: Boolean,
    nombreActual: String,
    cantidadActual: String,
    onNombreChange: (String) -> Unit,
    onCantidadChange: (String) -> Unit,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { onDismiss() },
            title = { Text("Editar producto") },
            text = {
                Column {
                    TextField(
                        value = nombreActual,
                        onValueChange = onNombreChange,
                        label = { Text("Nombre") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    TextField(
                        value = cantidadActual,
                        onValueChange = { nuevoValor ->
                            onCantidadChange(validarCantidad(nuevoValor))
                        },
                        label = { Text("Cantidad") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                }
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
