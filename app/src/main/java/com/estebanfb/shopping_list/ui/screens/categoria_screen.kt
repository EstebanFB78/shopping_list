package com.estebanfb.shopping_list.ui.screens

import com.estebanfb.shopping_list.ui.components.attentionFab.AttentionFab
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import com.estebanfb.shopping_list.viewmodel.ListaViewModel
import com.estebanfb.shopping_list.ui.components.dialog.NuevoElementoDialog
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun CategoriasScreen(
    viewModel: ListaViewModel,
    listaId: Int,
    navController: NavController,
    tipoLista: String,

) {

    val categorias by viewModel
        .obtenerCategorias(listaId)
        .collectAsState(initial = emptyList())

    var showDialog by remember { mutableStateOf(false) }
    var nombreCategoria by remember { mutableStateOf("") }


    val categoriasSugeridas = when (tipoLista) {

        "Supermercado" -> listOf(
            "Lácteos",
            "Almacén",
            "Bebidas",
            "Fiambrería",
            "Verdulería",
            "Perfumería",
            "Electro",
            "panadería",
            "Limpieza",
            "Pastas",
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

        "Otros" -> listOf(
            "General",
            "Otros"
        )

        else -> listOf(
            "General",
            "Otros"
        )
    }
    var categoriaSeleccionada by remember {
        mutableStateOf(categoriasSugeridas.first())
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Categorias De \n $tipoLista") },
                colors= TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
             actions = {
                 IconButton(onClick = {
                     // Navegar a la pantalla de compras solo para esta categoría
                     navController.navigate("main")
                 }) {
                     Icon(Icons.Filled.Home, contentDescription = "home",)
                 }
             }
            )


        },
        floatingActionButton = {
            AttentionFab(
                onClick = { showDialog = true },
                icon = Icons.Filled.Category,
                contentDescription = "Agregar categoría"
            )
        }


    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(categorias, key = { _, item -> item.id }) { index, categoria ->
                var visible by remember { mutableStateOf(false) }

                LaunchedEffect(categoria.id) {
                    delay(index * 120L)
                    visible = true
                }

                AnimatedVisibility(
                    visible = visible,
                    enter = slideInHorizontally(
                        initialOffsetX = { fullWidth -> fullWidth },
                        animationSpec = tween(500)
                    ) + fadeIn(animationSpec = tween(500)),
                    exit = fadeOut(animationSpec = tween(300)) + slideOutHorizontally()
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)

                    ) {

                        Row {
                            Text("${categoria.name}", modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                            // 🛒 Botón de Comprar (necesita el tipoLista)


  IconButton(onClick = {
                                navController.navigate("detail/$listaId/${categoria.id}/${categoria.name.replace(" ", "_")}/$tipoLista")
                            }) {
                                Icon(Icons.Filled.Menu, "Ver productos")
                            }
   IconButton(onClick = { viewModel.borrarCategoria(categoria) }) {
                                Icon(Icons.Filled.Delete, "Borrar", tint = MaterialTheme.colorScheme.error)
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
}