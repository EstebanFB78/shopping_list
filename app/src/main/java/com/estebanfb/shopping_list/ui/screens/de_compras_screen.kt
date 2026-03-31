@file:Suppress("DEPRECATION")

package com.estebanfb.shopping_list.ui.screens // Asegúrate que este sea el correcto
//import android.os.Build
//import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.estebanfb.shopping_list.utils.validarNumero
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.estebanfb.shopping_list.ui.components.dialog.BusquedaProductoDialog
import com.estebanfb.shopping_list.ui.components.dialog.WalletStatusDialog
import kotlinx.coroutines.launch


import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.navigation.NavController
import com.estebanfb.shopping_list.R
import com.estebanfb.shopping_list.utils.SoundManager
import com.estebanfb.shopping_list.utils.SoundType
import com.estebanfb.shopping_list.viewmodel.ListaViewModel
import kotlinx.coroutines.delay
import androidx.activity.compose.BackHandler
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeComprasScreen(
    viewModel: ListaViewModel,
    id: Int,
    esPorCategoria: Boolean,
    tipoLista: String,
    navController: NavController
) {
    val scope = rememberCoroutineScope()
    val compras by if (esPorCategoria) {
        viewModel.obtenerComprasPorCategoria(id)
    } else {
        viewModel.obtenerComprasPorLista(id)
    }.collectAsState(initial = emptyList())

    val comprasAgrupadas by remember {
        derivedStateOf { compras.groupBy { it.categoria } }
    }

    var showSearchDialog by remember { mutableStateOf(false) }
    var showWalletDialog by remember { mutableStateOf(false) }
    var showConfirmFinalizarDialog by remember { mutableStateOf(false) }
    // Eliminado: var listaFinalizada by remember { mutableStateOf(false) }
    // Ahora derivamos el estado desde la DB

    val listaActual by viewModel.obtenerLista(id).collectAsState(initial = null)

    // Si la lista está marcada como completa en BD, la UI debe quedar bloqueada
    val listaFinalizada = listaActual?.completa == true

    // Cuando la lista está finalizada, consumir el botón físico Atrás para evitar salidas por defecto
    BackHandler(enabled = listaFinalizada) {
        // no-op: prevenimos acción por defecto, el usuario debe usar el botón "Salir" del overlay
    }

    var bloqueandoPantalla by remember { mutableStateOf(false) }
    var operacion by remember { mutableStateOf("") } // "finalizar" | "repetir" | ""
    var forceLocked by remember { mutableStateOf(false) }

    // Bloqueada = estado persistente en BD o bloqueo forzado local (mientras se actualiza)
    val bloqueada = listaFinalizada || forceLocked

    val total by remember {
        derivedStateOf {
            compras.sumOf { compra ->
                if (compra.comprado) {
                    val p = compra.precio?.toDoubleOrNull() ?: 0.0
                    val c = compra.cantidad.replace(",", ".").toDoubleOrNull() ?: 1.0
                    p * c
                } else 0.0
            }
        }
    }

    val estaCompleta = compras.isNotEmpty() && compras.all { it.comprado }
    val context = LocalContext.current
    val soundManager = remember { SoundManager(context) }
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.hoja_papel),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Lista de Productos", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }, enabled = !listaFinalizada) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                        }
                    },
                    actions = {
                        // Deshabilitamos acciones si la lista terminó
                        IconButton(
                            onClick = { showSearchDialog = true },
                            enabled = !listaFinalizada
                        ) {
                            Icon(Icons.Default.Search, contentDescription = "Buscar")
                        }
                        IconButton(
                            onClick = { showWalletDialog = true },
                            enabled = !listaFinalizada
                        ) {
                            Icon(Icons.Default.AccountBalanceWallet, contentDescription = "Billetera")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .imePadding()
                    .padding(horizontal = 16.dp)
            ) {
                if (estaCompleta) {
                    // Mostrar la tarjeta sólo si la lista aún no está finalizada
                    if (!listaFinalizada) {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFD4EDDA)
                            ),
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "¡LISTA COMPLETA! 🎉",
                                    color = Color(0xFF155724),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )

                                Button(
                                    onClick = {
                                        // Pedimos confirmación antes de finalizar la lista
                                        showConfirmFinalizarDialog = true
                                    },
                                    modifier = Modifier.padding(top = 8.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF155724)
                                    )
                                ) {
                                    Text("Finalizar")
                                }
                            }
                        }
                    }
                }

                // Atenuamos la lista si está finalizada
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .alpha(if (bloqueada) 0.5f else 1f),
                    contentPadding = PaddingValues(bottom = 20.dp)
                ) {
                    comprasAgrupadas.forEach { (nombreCategoria, listaDeItems) ->
                        item {
                            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                                HorizontalDivider(thickness = 2.dp, color = Color.Gray)
                                Text(
                                    text = nombreCategoria.uppercase(),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Color.DarkGray,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                                HorizontalDivider(thickness = 2.dp, color = Color.Gray)
                            }
                        }

                        items(listaDeItems, key = { it.id }) { compra ->
                            var precioLocal by remember(compra.id) { mutableStateOf(compra.precio ?: "") }

                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1.5f)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Checkbox(
                                            checked = compra.comprado,
                                            onCheckedChange = {
                                                viewModel.actualizarCheckCompra(compra.id, it, tipoLista)
                                                soundManager.play(SoundType.CHECK_PRODUCTOS)
                                            },
                                            enabled = !bloqueada // 🔒 Bloqueado
                                        )

                                        // Mostrar nombre y cantidad debajo
                                        Column(modifier = Modifier.padding(start = 8.dp)) {
                                            Text(
                                                text = compra.nombreProducto,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Medium,
                                                textDecoration = if (compra.comprado) TextDecoration.LineThrough else TextDecoration.None
                                            )
                                          //  Spacer(modifier = Modifier.height(2.dp))
                                            // Formateamos la cantidad con una 'x' delante (ej. x12)
                                         Row() {
                                             Text(
                                                 text = "x${compra.cantidad.ifBlank { "1" }}",
                                                 fontSize = 12.sp,
                                                 color = Color.DarkGray)
                                                 if (!compra.tiendaOrigen.isNullOrBlank()) {
                                                     Spacer(modifier = Modifier.height(4.dp))
                                                     Text(
                                                     text = compra.tiendaOrigen ?: "",
                                                     fontSize = 8.sp,
                                                     color = Color.Red
                                                 )
                                                 }
                                         }


                                            // Mostrar tienda de origen (si existe) — ej: "Comprar en: Chino"

                                        }
                                    }
                                }

                                OutlinedTextField(
                                    value = precioLocal,
                                    onValueChange = { nuevoValor ->
                                        val validado = validarNumero(nuevoValor)
                                        precioLocal = validado
                                        viewModel.actualizarPrecioCompra(compra.id, validado)
                                    },
                                    modifier = Modifier.width(100.dp),
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    singleLine = true,
                                    enabled = !bloqueada && !compra.comprado // 🔒 Bloqueado
                                )
                            }
                        }
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).alpha(if (listaFinalizada) 0.6f else 1f),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("TOTAL:", fontWeight = FontWeight.Bold)
                        Text("$${String.format(Locale.getDefault(), "%.2f", total)}", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Cuando la BD confirme que la lista está finalizada, apagar el spinner local
        LaunchedEffect(key1 = listaFinalizada) {
            if (listaFinalizada) {
                // La lista ya está marcada en BD, dejamos que el overlay finalizado se muestre
                bloqueandoPantalla = false
                operacion = ""
                // quitar el bloqueo forzado cuando la BD confirmó
                forceLocked = false
            }
        }

        if (bloqueandoPantalla && !listaFinalizada) {
            Box(
                modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.6f)).clickable(enabled = true) {},
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Color.White)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = when (operacion) {
                            "finalizar" -> "Finalizando lista..."
                            "repetir" -> "Generando nueva lista..."
                            else -> "Procesando..."
                        },
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Overlay que bloquea toda la pantalla cuando la lista está finalizada o hay bloqueo forzado
        if (bloqueada) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f))
                    .clickable(enabled = true) {},
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.padding(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        // Si la BD todavía no confirmó,
                        // mostrar texto de espera, sino mostrar lista finalizada
                        if (listaFinalizada) {
                            Text("LISTA FINALIZADA ✅",
                                color = Color(0xFF155724),
                                fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        } else {
                            Text("Finalizando...",
                                color = Color(0xFF155724),
                                fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(onClick = {
                                bloqueandoPantalla = true
                                operacion = "repetir"
                                // forzamos bloqueo mientras se genera la nueva lista
                                forceLocked = true
                                viewModel.repetirLista(id)
                                scope.launch {
                                    delay(800)
                                    navController.popBackStack()
                                }
                            }) {
                                Text("Repetir Lista")
                            }

                            OutlinedButton(onClick = {
                                // Salir sin repetir; navegar atrás
                                navController.popBackStack()
                            }) {
                                Text("Salir")
                            }
                        }
                    }
                }
            }
        }
    }

    // Diálogos existentes...
    // Diálogo de confirmación para finalizar la lista
    if (showConfirmFinalizarDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmFinalizarDialog = false },
            title = { Text("Confirmar finalización") },
            text = { Text("Si finaliza la lista ya no podrá interactuar con esta, pero podrá crear otra igual.") },
            confirmButton = {
                TextButton(onClick = {
                    showConfirmFinalizarDialog = false
                    // Bloqueo inmediato para evitar interacciones mientras la BD se actualiza
                    operacion = "finalizar"
                    bloqueandoPantalla = true
                    // forzamos bloqueo local inmediato para evitar interacciones
                    forceLocked = true
                    viewModel.finalizarLista(id)
                    soundManager.play(SoundType.FINAL_COMPRA)
                }) { Text("Sí, finalizar") }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmFinalizarDialog = false }) { Text("Cancelar") }
            }
        )
    }

    if (showSearchDialog) {
        BusquedaProductoDialog(
            resultados = viewModel.resultadosBusqueda,
            onQueryChange = { viewModel.realizarBusqueda(it) },
            onDismiss = { showSearchDialog = false }
        )
    }

    if (showWalletDialog) {
        WalletStatusDialog(
            showDialog = true,
            dineroCargado = viewModel.balanceBilletera,
            dineroGastado = total,
            onDismiss = { showWalletDialog = false }
        )
    }
}