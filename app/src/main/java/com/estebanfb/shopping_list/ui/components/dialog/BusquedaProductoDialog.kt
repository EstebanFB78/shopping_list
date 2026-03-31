package com.estebanfb.shopping_list.ui.components.dialog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
// IMPORTANTE: Importamos TU clase de modelo
import com.estebanfb.shopping_list.data.model.SearchResult

@Composable
fun BusquedaProductoDialog(
    resultados: List<SearchResult>, // Cambiado el tipo de lista
    onQueryChange: (String) -> Unit,
    onDismiss: () -> Unit

) {
    // Estado local para que el TextField permita escribir
    var textoBusqueda by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Comparar precios") },
        text = {
            Column {
                OutlinedTextField(
                    value = textoBusqueda,
                    onValueChange = {
                        textoBusqueda = it
                        onQueryChange(it) // Notifica al ViewModel para buscar
                    },
                    label = { Text("Nombre del producto (ej: leche)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Si no hay resultados y hay texto, mostrar mensaje
                if (resultados.isEmpty() && textoBusqueda.isNotEmpty()) {
                    Text(
                        "No se encontraron precios",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }

                LazyColumn(modifier = Modifier.heightIn(max = 400.dp)) {
                    items(resultados) { res ->
                        Card(
                            modifier = Modifier
                                .padding(vertical = 4.dp)
                                .fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                // Ahora reconoce esElMasBarato
                                containerColor = if (res.esElMasBarato) Color(0xFFD4EDDA) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(res.productoNombre, fontWeight = FontWeight.Bold)
                                    Text("Lista: ${res.nombreLista}", style = MaterialTheme.typography.bodySmall)
                                }

                                // Formateo de precio a 2 decimales
                                Text(
                                    text = "$ ${String.format("%.2f", res.precio)}",
                                    color = if (res.esElMasBarato) Color(0xFF155724) else Color.Unspecified,
                                    fontWeight = FontWeight.Black
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Cerrar") }
        }
    )
}