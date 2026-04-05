package com.estebanfb.shopping_list.ui.screens
import com.estebanfb.shopping_list.R
import android.media.MediaPlayer
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.estebanfb.shopping_list.data.database.entities.ProductEntity
import com.estebanfb.shopping_list.ui.components.dialog.BusquedaProductoDialog
import com.estebanfb.shopping_list.ui.components.dialog.EditarProductoDialog
import com.estebanfb.shopping_list.ui.components.dialog.ProductoDuplicadoDialog
import com.estebanfb.shopping_list.utils.SoundManager
import com.estebanfb.shopping_list.utils.SoundType
import com.estebanfb.shopping_list.utils.sugerenciasPorCategoria
import com.estebanfb.shopping_list.utils.validarCantidad
import com.estebanfb.shopping_list.viewmodel.ListaViewModel
import androidx.compose.material3.TextFieldDefaults

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaDetailScreen(
    listaId: Int,    viewModel: ListaViewModel,
    categoriaId: Int,
    nombreCategoria: String,
    tipoLista: String, // 👈 AÑADIR ESTO
    navController: NavController
) {
    val productos by viewModel
        .obtenerProductos(categoriaId)
        .collectAsState(initial = emptyList())

    var nuevoProducto by remember { mutableStateOf("") }
    var cantidadProducto by remember { mutableStateOf("") }
    var showEditarDialog by remember { mutableStateOf(false) }
    var productoAEditar by remember { mutableStateOf<ProductEntity?>(null) }
    var nombreEdicion by remember { mutableStateOf("") }
    var cantidadEdicion by remember { mutableStateOf("") }
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val sugerencias = sugerenciasPorCategoria(nombreCategoria)
    val sugerenciasFiltradas = sugerencias.filter { it.contains(nuevoProducto, ignoreCase = true) }
    var showSearchDialog by remember { mutableStateOf(false) }

    val soundManager = remember { SoundManager(context) }
    // MEJORA: Scroll automático más inteligente
    LaunchedEffect(productos.size) {
        if (productos.isNotEmpty()) {
            // Esperamos un instante a que la UI procese el nuevo item y luego scrolleamos
            kotlinx.coroutines.delay(100)
            listState.animateScrollToItem(productos.lastIndex)
        }
    }

    // --- DIÁLOGOS ---
    ProductoDuplicadoDialog(
        showDialog = viewModel.mostrarDialogDuplicado,
        onDismiss = { viewModel.mostrarDialogDuplicado = false }
    )

    EditarProductoDialog(
        showDialog = showEditarDialog,
        nombreActual = nombreEdicion,
        cantidadActual = cantidadEdicion,
        onNombreChange = { nombreEdicion = it },
        onCantidadChange = { cantidadEdicion = it },
        onDismiss = { showEditarDialog = false },
        onConfirm = {
            productoAEditar?.let {
                viewModel.editarProductoCompleto(it, nombreEdicion, cantidadEdicion, nombreCategoria, listaId)
            }
            showEditarDialog = false
        }
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(nombreCategoria) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                },

                actions = {
                    // Cambia la línea que tienes seleccionada por esta:
                    IconButton(onClick = {

                        navController.navigate("categorias/$listaId/$tipoLista/$nombreCategoria")

                    }) {
                        Icon (Icons.Filled.Category, contentDescription = null, )

                    }
                    IconButton(onClick = {
                        // Navegar a la pantalla de compras solo para esta categoría
                        navController.navigate("main")
                    }) {
                        Icon(Icons.Filled.Home, contentDescription = "home",     )
                    }
                    IconButton(onClick = { showSearchDialog = true }) {
                        Icon(Icons.Default.Search, "Buscar",   )
                    }

                },


            )

            // 🔍 BÚSQUEDA

        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 8.dp)
                .imePadding() // Maneja el espacio del teclado
        ) {
            // SECCIÓN FIJA: Agregar producto
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(2.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,

                )
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = "Agregar producto", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        var expandedProd by remember { mutableStateOf(false) }

                        ExposedDropdownMenuBox(
                            expanded = expandedProd,
                            onExpandedChange = { expandedProd = !expandedProd },
                            modifier = Modifier.weight(2f)
                        ) {
                            TextField(
                                value = nuevoProducto,

                                onValueChange = {
                                    nuevoProducto = it
                                    expandedProd = it.isNotEmpty()
                                },
                                label = { Text("Producto") },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth(),
                                singleLine = true,
                                colors = TextFieldDefaults.colors(

                                    unfocusedTextColor = MaterialTheme.colorScheme.primary,
                                    focusedContainerColor = MaterialTheme.colorScheme.primary,
                                    unfocusedContainerColor = MaterialTheme.colorScheme.primary,
                                    cursorColor = MaterialTheme.colorScheme.primary,
                                    focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                                    unfocusedIndicatorColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )

                            )
                            ExposedDropdownMenu(
                                expanded = expandedProd && sugerenciasFiltradas.isNotEmpty(),
                                onDismissRequest = { expandedProd = false }
                            ) {
                                sugerenciasFiltradas.forEach { sugerencia ->
                                    DropdownMenuItem(
                                        text = { Text(sugerencia) },
                                        onClick = {
                                            nuevoProducto = sugerencia
                                            expandedProd = false
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        TextField(
                            value = cantidadProducto,
                            onValueChange = { cantidadProducto = validarCantidad(it) },
                            modifier = Modifier.weight(1f),
                            label = { Text("Cant.") },
                            singleLine = true,
                            colors = TextFieldDefaults.colors(

                                unfocusedTextColor = MaterialTheme.colorScheme.primary,
                                focusedContainerColor = MaterialTheme.colorScheme.primary,
                                unfocusedContainerColor = MaterialTheme.colorScheme.primary,
                                cursorColor = MaterialTheme.colorScheme.primary,
                                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                                unfocusedIndicatorColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )

                        )

                        Spacer(modifier = Modifier.width(8.dp))


                        Button(
                            onClick = {
                                if (nuevoProducto.isNotBlank()) {

                                    soundManager.play(SoundType.AGREGAR) // 🔊 ← ACÁ agregás el sonido

                                    val cant = if (cantidadProducto.isBlank()) "1" else cantidadProducto
                                    viewModel.agregarProductoConValidacion(
                                        nuevoProducto,
                                        cant,
                                        categoriaId,
                                        nombreCategoria,
                                        listaId,
                                        productos
                                    )
                                    nuevoProducto = ""
                                    cantidadProducto = ""
                                }
                            },
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("+", style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onTertiary)
                        }
                    }
                }
            }

            // SECCIÓN SCROLLABLE: Lista de productos
            // Usamos weight(1f) para que ocupe todo el espacio restante y permita el scroll
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 32.dp), // Espacio extra al final
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                itemsIndexed(productos, key = { _, item -> item.id }) { index, producto ->

                    // MEJORA: Solo animamos los items que NO estaban en la lista antes
                    // o usamos un delay más corto para evitar que el scroll se pierda
                    var visible by remember { mutableStateOf(false) }
                    LaunchedEffect(producto.id) {
                        visible = true
                    }

                    AnimatedVisibility(
                        visible = visible,
                        enter = slideInHorizontally(initialOffsetX = { it }) + fadeIn(),
                        exit = fadeOut() + slideOutHorizontally(targetOffsetX = { it }),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = producto.name, style = MaterialTheme.typography.bodyLarge)
                                    Text(text = "Cantidad: ${producto.quantity}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Row {
                                    IconButton(onClick = {
                                        productoAEditar = producto
                                        nombreEdicion = producto.name
                                        cantidadEdicion = producto.quantity
                                        showEditarDialog = true
                                    }) {
                                        Icon(Icons.Default.Edit, "Editar", tint = Color.Black)
                                    }
                                    IconButton(onClick = { viewModel.borrarProducto(producto) }) {
                                        Icon(Icons.Filled.Delete, "Eliminar", tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    if (showSearchDialog) {
        BusquedaProductoDialog   (
            resultados = viewModel.resultadosBusqueda,
            onQueryChange = { viewModel.realizarBusqueda(it) },
            onDismiss = { showSearchDialog = false }
        )
    }
}

fun apply(block: Any) {}
