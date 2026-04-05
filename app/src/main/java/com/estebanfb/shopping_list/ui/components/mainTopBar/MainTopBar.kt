package com.estebanfb.shopping_list.ui.components.mainTopBar

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CompareArrows
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.sp
import com.estebanfb.shopping_list.utils.SoundManager
import com.estebanfb.shopping_list.utils.SoundType

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun MainTopAppBar(
    title: String,
    subtitle: String,
    filtroActual: String,
    opcionesFiltro: List<String>,
    scrollBehavior: TopAppBarScrollBehavior,
    onSearchClick: () -> Unit,
    onFilterSelected: (String) -> Unit,
    onWalletClick: () -> Unit,
    onSmartListClick: () -> Unit,
    onDashboardClick: () -> Unit,
    onComparativeClick: () -> Unit
) {
    // 0 = Expandido, 1 = Colapsado
    val fraction = scrollBehavior.state.collapsedFraction
    val inverseFraction = 1f - fraction
    val context = LocalContext.current
    val soundManager = remember { SoundManager(context) }
    var showFilterMenu by remember { mutableStateOf(false) }
    var showDashboardMenu by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.primaryContainer,
        shadowElevation = lerp(0.dp, 8.dp, fraction)
    ) {
        LargeTopAppBar(
            title = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 5.dp)
                        .graphicsLayer {
                            // Sutil subida del título al colapsar
                            translationY = (-15 * fraction)
                        }
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontSize = (25 + (10 * inverseFraction)).sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )

                    // El subtítulo desaparece rápido al empezar a subir
                    if (inverseFraction > 0.5f) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.graphicsLayer {
                                // Mapeamos 0.5-1.0 a 0.0-1.0 para un fade suave
                                alpha = (inverseFraction - 0.5f) * 2f
                            },
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )
                    }
                }
            },
            actions = {
                // 🎨 FILA DE ICONOS CON DESPLAZAMIENTO UNIFORME
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(
                        lerp(2.dp, 25.dp, inverseFraction) // Se agrupan al subir

                    ),
                    modifier = Modifier
                        .padding(end = 2.dp)
                        .graphicsLayer {
                            // 1. DESVANECIMIENTO: Desaparecen totalmente al llegar al 40% del colapso
                            // Así no se ven cuando la barra ya es pequeña.
                            alpha = ((inverseFraction - 0.5f) * 2f).coerceIn(0f, 1f)

                            // 2. DESPLAZAMIENTO X: Vienen desde la derecha (fuera de pantalla)
                            translationX = (150 * fraction)

                            // 3. DESPLAZAMIENTO Y: Se posicionan en el centro del área expandida
                            translationY = (50 * inverseFraction)
                        }
                ) {





                    // ✨ LISTA INTELIGENTE
                    IconButton(onClick = {
                        onSmartListClick()
                        soundManager.play(SoundType.TOQUES)

                       }) {


                        Icon(Icons.Default.AutoAwesome, "Inteligente")

                    }

                    // 📊 ESTADÍSTICAS
                    Box {
                        IconButton(onClick = {
                            soundManager.play(SoundType.TOQUES)
                            showDashboardMenu = true }) {
                            Icon(Icons.Default.AutoGraph, "Estadísticas")
                        }
                        DropdownMenu(
                            expanded = showDashboardMenu,
                            onDismissRequest = { showDashboardMenu = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Resumen Mensual") },
                                onClick = {
                                    onDashboardClick()
                                    showDashboardMenu = false
                                },
                                leadingIcon = { Icon(Icons.Default.PieChart, null) }
                            )
                            DropdownMenuItem(
                                text = { Text("Comparativo (3 meses)") },
                                onClick = {
                                    onComparativeClick()
                                    showDashboardMenu = false
                                },
                                leadingIcon = { Icon(Icons.AutoMirrored.Filled.CompareArrows, null) }
                            )
                        }
                    }
                    // 👁️ FILTRAR
                    Box {
                        IconButton(onClick = {
                            soundManager.play(SoundType.TOQUES)
                            showFilterMenu = true }) {
                            Icon(
                                imageVector = Icons.Default.Visibility,
                                contentDescription = "Filtrar",
                                tint = if (filtroActual != "Todas") Color.Yellow else LocalContentColor.current
                            )
                        }
                        DropdownMenu(
                            expanded = showFilterMenu,
                            onDismissRequest = { showFilterMenu = false }
                        ) {
                            opcionesFiltro.forEach { tipo ->
                                DropdownMenuItem(
                                    text = { Text(tipo) },
                                    onClick = {
                                        onFilterSelected(tipo)
                                        showFilterMenu = false
                                    },
                                    leadingIcon = {
                                        if (filtroActual == tipo) Icon(Icons.Default.Check, null)
                                    }
                                )
                            }
                        }
                    }
                    // 🔍 BÚSQUEDA
                    IconButton(onClick =
                        {   soundManager.play(SoundType.TOQUES)
                            onSearchClick()
                        }

                    ) {
                        Icon(Icons.Default.Search, "Buscar")
                    }
                    IconButton(onClick = {
                        soundManager.play(SoundType.TOQUES)
                        onWalletClick()  }) {
                        Icon( Icons.Default.AccountBalanceWallet, "Billetera" )
                    }
                }
            },
            scrollBehavior = scrollBehavior,
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent,
                scrolledContainerColor = Color.Transparent,
                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        )
    }
}