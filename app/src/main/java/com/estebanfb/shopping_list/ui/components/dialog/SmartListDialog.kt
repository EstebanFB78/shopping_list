package com.estebanfb.shopping_list.ui.components.dialog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.estebanfb.shopping_list.utils.SoundManager
import com.estebanfb.shopping_list.utils.SoundType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmartListDialog(
    showDialog: Boolean,
    tipos: List<String>,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var tipoSeleccionado by remember(showDialog) { 
        mutableStateOf(if (tipos.isNotEmpty()) tipos[0] else "Personalizada")
    }
    var expanded by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val soundManager = remember { SoundManager(context) }
    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Crear Lista Inteligente") },
            text = {
                Column {
                    Text("Selecciona el tipo de lista para buscar los mejores precios:")
                    Spacer(modifier = Modifier.height(16.dp))

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = tipoSeleccionado,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Tipo") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            tipos.forEach { tipo ->
                                DropdownMenuItem(
                                    text = { Text(tipo) },
                                    onClick = {
                                        tipoSeleccionado = tipo
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { onConfirm(tipoSeleccionado)
                    soundManager.play (SoundType.LISTA_MAGICA) }) {
                    Text("Crear")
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
