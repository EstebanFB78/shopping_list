package com.estebanfb.shopping_list.ui.components.bottonsheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.estebanfb.shopping_list.viewmodel.ListaViewModel
import com.estebanfb.shopping_list.ui.components.reactive.TextoProgreso
import com.estebanfb.shopping_list.ui.components.dialog.NuevoElementoDialog

@Composable
fun CategoriasBottomSheetContent(
    viewModel: ListaViewModel,
    listaId: Int,
    tipoLista: String,
    navController: NavController
) {

    val categorias by viewModel
        .obtenerCategorias(listaId)
        .collectAsState(initial = emptyList())

    var showDialog by remember { mutableStateOf(false) }
    var categoriaSeleccionada by remember { mutableStateOf("General") }

    val categoriasSugeridas = when (tipoLista) {

        "Supermercado" -> listOf(
            "Lácteos",
            "Almacén",
            "Bebidas",
            "Fiambrería",
            "Verdulería",
            "Perfumería",
            "Electro",
            "Otros"
        )

        "Farmacia" -> listOf(
            "Analgésicos",
            "Higiene",
            "Ortopedia",
            "Bebés",
            "Dermocosmética",
            "Vitaminas",
            "Otros"
        )

        "Ferretería" -> listOf(
            "Herramientas",
            "Electricidad",
            "Pintura",
            "Plomería",
            "Tornillería",
            "Jardín",
            "Otros"
        )
        "Obra" -> listOf(
            "Áridos",
            "Herrería",
            "Ladrillos",
            "Materiales",
            "Cerámicos",
            "Revestimientos",
            "Yesería",
            "Otros"
        )
        "Librería" -> listOf(
            "Cuadernos",
            "Escritura",
            "Dibujo",
            "Papel",
            "Oficina",
            "Escolar",
            "Manualidades"
        )
        else -> listOf("General", "Otros")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Button(
            onClick = { showDialog = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar categoría")
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(categorias) { categoria ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column(modifier = Modifier.weight(1f)) {

                            Text(
                                text = categoria.name,
                                style = MaterialTheme.typography.bodyLarge
                            )

                            TextoProgreso(
                                viewModel = viewModel,
                                categoriaId = categoria.id
                            )
                        }

                        Row {

                            IconButton(
                                onClick = {
                                    navController.navigate("comprar_categoria/${categoria.id}/$tipoLista")
                                }
                            ) {
                                Icon(Icons.Filled.ShoppingCart, contentDescription = "Comprar")
                            }

                            IconButton(
                                onClick = {
                                    navController.navigate("detail/$listaId/${categoria.id}/${categoria.name.replace(" ", "_")}/$tipoLista")
                                }
                            ) {
                                Icon(Icons.Filled.Menu, contentDescription = "Ver")
                            }

                            IconButton(
                                onClick = {
                                    viewModel.borrarCategoria(categoria)
                                }
                            ) {
                                Icon(
                                    Icons.Filled.Delete,
                                    contentDescription = "Borrar",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    NuevoElementoDialog(
        showDialog = showDialog,
        titulo = "Nueva categoría",
        subtitulo = "Tipo de categoría",
        valor = categoriaSeleccionada,
        etiquetaCampo = "Categoría",
        tipoSeleccionado = categoriaSeleccionada,
        tipos = categoriasSugeridas,
        onValorChange = { categoriaSeleccionada = it },
        onTipoChange = { categoriaSeleccionada = it },
        onDismiss = { showDialog = false },
        onConfirm = {

            viewModel.agregarCategoria(categoriaSeleccionada, listaId)

            categoriaSeleccionada = categoriasSugeridas.first()
            showDialog = false
        }
    )
}
