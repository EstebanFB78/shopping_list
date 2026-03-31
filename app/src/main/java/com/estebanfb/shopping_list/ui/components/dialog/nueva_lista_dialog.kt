package com.estebanfb.shopping_list.ui.components.dialog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.estebanfb.shopping_list.utils.SoundManager
import com.estebanfb.shopping_list.utils.SoundType
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuevoElementoDialog(
    showDialog: Boolean,
    titulo: String,
    subtitulo: String,
    valor: String,
    etiquetaCampo: String,
    tipoSeleccionado: String,
    tipos: List<String>,
    onValorChange: (String) -> Unit,
    onTipoChange: (String) -> Unit,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val soundManager = remember { SoundManager(context) }
    var expanded by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { onDismiss() },
            title = { Text(titulo) },
            text = {

                Column {

                    TextField(
                        value = valor,
                        onValueChange = onValorChange,
                        label = { Text(etiquetaCampo) }
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {

                        TextField(
                            readOnly = true,
                            value = tipoSeleccionado,
                            onValueChange = {},
                            label = { Text(subtitulo) },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                            },
                            modifier = Modifier.menuAnchor()
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {

                            tipos.forEach { tipo ->

                                DropdownMenuItem(
                                    text = { Text(tipo) },
                                    onClick = {
                                        onTipoChange(tipo)
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            },

            // ... dentro de NuevoElementoDialog
            confirmButton = {
                TextButton(onClick = {
                    // Aplicamos la normalización antes de confirmar
                    if (valor.isNotBlank()) {

                        onValorChange(valor.trim().take(20)) // Ejemplo: limitar a 20 caracteres
                        onConfirm()
                        scope.launch {
                            delay(400)
                            soundManager.play(SoundType.VIENTO)
                        }
                    }
                }) {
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