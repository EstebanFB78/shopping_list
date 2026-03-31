package com.estebanfb.shopping_list.ui.main_screen

import com.estebanfb.shopping_list.ui.components.dialog.BusquedaProductoDialog
import com.estebanfb.shopping_list.ui.components.attentionFab.AttentionFab
import com.estebanfb.shopping_list.ui.components.card.ListaCard
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.estebanfb.shopping_list.data.database.entities.ListaEntity
import com.estebanfb.shopping_list.ui.components.bottonsheet.CategoriasBottomSheetContent
import com.estebanfb.shopping_list.ui.components.mainTopBar.MainTopAppBar
import com.estebanfb.shopping_list.ui.components.dialog.EditarNombreDialog
import com.estebanfb.shopping_list.ui.components.dialog.LoadWalletDialog
import com.estebanfb.shopping_list.ui.components.dialog.NuevoElementoDialog
import com.estebanfb.shopping_list.ui.components.dialog.SinReferenciasDialog
import com.estebanfb.shopping_list.ui.components.dialog.SmartListDialog
import com.estebanfb.shopping_list.viewmodel.ListaViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: ListaViewModel, navController: NavController) {

    var showDialog by remember { mutableStateOf(false) }
    var nombreLista by remember { mutableStateOf("") }
    var tipoLista by remember { mutableStateOf("Personalizada") }
    var showEditarDialog by remember { mutableStateOf(false) }
    var listaSeleccionada by remember { mutableStateOf<ListaEntity?>(null) }
    var nuevoNombreLista by remember { mutableStateOf("") }
    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false
    )
    var showSearchDialog by remember { mutableStateOf(false) }
    var showWalletDialog by remember { mutableStateOf(false) }

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    val tiposLista = listOf(
        "Supermercado",
        "Farmacia",
        "Ferretería",
        "Librería",
        "Obra",
        "Personalizada",
        "Otros"
    )

    val listas by viewModel.listasFiltradas.collectAsState(initial = emptyList())
    val filtroActual by viewModel.filtroTipo.collectAsState()

    val opcionesFiltro = listOf("Todas", "Supermercado", "Farmacia", "Ferretería", "Obra", "Personalizada", "Otros")
    var showSmartListDialog by remember { mutableStateOf(false) }

    // Snackbar para confirmar creación de listas mágicas
    val snackbarHostState = remember { androidx.compose.material3.SnackbarHostState() }
    val ultimaCreadaId = viewModel.ultimaListaCreadaId

    // Estado de lista para poder scrollear a la lista creada
    val listState = rememberLazyListState()

    LaunchedEffect(ultimaCreadaId) {
        if (ultimaCreadaId != 0) {
            snackbarHostState.showSnackbar("Lista mágica creada")
            // Intentar scrollear hasta la lista creada
            val idx = listas.indexOfFirst { it.id == ultimaCreadaId }
            if (idx >= 0) {
                listState.animateScrollToItem(idx)
            }
            // Intentar obtener la entidad de la lista y abrir el bottom sheet para mostrarla
            try {
                val listaCreada = viewModel.obtenerLista(ultimaCreadaId).first()
                listaCreada?.let {
                    listaSeleccionada = it
                    showBottomSheet = true
                }
            } catch (e: Exception) {
                // ignore
            }
            // opcional: podríamos navegar o resetear el id desde el ViewModel si se desea
        }
    }

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MainTopAppBar(
                title = "Mis listas de compras",
                subtitle = if (filtroActual == "Todas")
                    "${listas.size} listas creadas"
                else
                    "Filtrando por: $filtroActual (${listas.size})",
                filtroActual = filtroActual,
                opcionesFiltro = opcionesFiltro,
                scrollBehavior = scrollBehavior,
                onSearchClick = { showSearchDialog = true },
                onFilterSelected = { tipo -> viewModel.establecerFiltro(tipo) },
                onSmartListClick = { showSmartListDialog = true },
                onDashboardClick = { navController.navigate("dashboard") },
                onComparativeClick = { navController.navigate("comparativo") },
                onWalletClick = { showWalletDialog = true }
            )
        },
        snackbarHost = { androidx.compose.material3.SnackbarHost(hostState = snackbarHostState) },
        floatingActionButton = {
            AttentionFab(
                onClick = { showDialog = true },
                icon = Icons.Filled.Create,
                contentDescription = "Crear lista"
            )
        }
    ) { innerPadding ->

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 10.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            itemsIndexed(listas, key = { _, item -> item.id }) { index, lista ->
                var visible by remember { mutableStateOf(false) }

                LaunchedEffect(lista.id) {
                    delay(index * 100L)
                    visible = true
                }

                AnimatedVisibility(
                    visible = visible,
                    enter = slideInHorizontally(
                        initialOffsetX = { fullWidth -> fullWidth },
                        animationSpec = tween(durationMillis = 500)
                    ) + fadeIn(animationSpec = tween(500)),
                    exit = fadeOut() + slideOutHorizontally(targetOffsetX = { it }),
                    modifier = Modifier.animateItem()
                ) {
                    ListaCard(
                        lista = lista,
                        navController = navController,
                        onDelete = { viewModel.borrarLista(lista) },
                        onEdit = {
                            listaSeleccionada = lista
                            nuevoNombreLista = lista.nombre
                            showEditarDialog = true
                        },
                        onItemsClick = {
                            listaSeleccionada = lista
                            showBottomSheet = true
                        }
                    )
                }
            }
        }

        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState
            ) {
                listaSeleccionada?.let { lista ->
                    CategoriasBottomSheetContent(
                        viewModel = viewModel,
                        listaId = lista.id,
                        tipoLista = lista.tipo,
                        navController = navController
                    )
                }
            }
        }

        SmartListDialog(
            showDialog = showSmartListDialog,
            tipos = tiposLista,
            onDismiss = { showSmartListDialog = false },
            onConfirm = { tipoSeleccionado ->
                viewModel.crearListaInteligente(tipoSeleccionado)
                showSmartListDialog = false
            }
        )

        SinReferenciasDialog(
            showDialog = viewModel.mostrarDialogSinReferencias,
            tipo = filtroActual,
            onDismiss = { viewModel.mostrarDialogSinReferencias = false }
        )

        NuevoElementoDialog(
            showDialog = showDialog,
            titulo = "Crear lista",
            subtitulo = "Tipo de lista",
            valor = nombreLista,
            etiquetaCampo = "Nombre de la lista",
            tipoSeleccionado = tipoLista,
            tipos = tiposLista,
            onValorChange = { nombreLista = it },
            onTipoChange = { tipoLista = it },
            onDismiss = { showDialog = false },
            onConfirm = {
                viewModel.agregarLista(nombreLista, tipoLista)
                nombreLista = ""
                showDialog = false
            }
        )

        EditarNombreDialog(
            showDialog = showEditarDialog,
            titulo = "Editar lista",
            nombreActual = nuevoNombreLista,
            etiquetaCampo = "Nuevo nombre",
            onNombreChange = { nuevoNombreLista = it },
            onDismiss = { showEditarDialog = false },
            onConfirm = {
                listaSeleccionada?.let {
                    viewModel.editarLista(it.copy(nombre = nuevoNombreLista))
                }
                showEditarDialog = false
            }
        )

        if (showSearchDialog) {
            BusquedaProductoDialog(
                resultados = viewModel.resultadosBusqueda,
                onQueryChange = { viewModel.realizarBusqueda(it) },
                onDismiss = { showSearchDialog = false }
            )
        }

        LoadWalletDialog(
            showDialog = showWalletDialog,
            balanceActual = viewModel.balanceBilletera,
            onDismiss = { showWalletDialog = false },
            onConfirm = { nuevoMonto ->
                viewModel.actualizarBalance(nuevoMonto)
            }
        )
    }
}
