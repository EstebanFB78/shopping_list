package com.estebanfb.shopping_list.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.TrendingDown
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.estebanfb.shopping_list.viewmodel.ListaViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(viewModel: ListaViewModel, navController: NavController) {
    val calendar = Calendar.getInstance()
    val currentMonth = calendar.get(Calendar.MONTH)
    val currentYear = calendar.get(Calendar.YEAR)

    // Observamos los datos del ViewModel
    val stats by viewModel.obtenerEstadisticasMes(currentMonth, currentYear).collectAsState(initial = emptyList())
    val ranking by viewModel.obtenerRankingProductos(currentMonth, currentYear).collectAsState(initial = emptyList())

    val totalMes = stats.sumOf { it.total }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard Supermercado") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. GASTO TOTAL
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Gasto Total del Mes", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "$${String.format("%.2f", totalMes)}",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // 2. GASTO POR CATEGORÍA (%)
            item {
                Text("Distribución por Categoría", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }

            items(stats) { catTotal ->
                val porcentaje = if (totalMes > 0) (catTotal.total / totalMes).toFloat() else 0f
                CategoryProgressItem(catTotal.categoria, catTotal.total, porcentaje)
            }

            // 3. PRODUCTOS TOP Y BOTTOM
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val masComprado = ranking.firstOrNull()
                    val menosComprado = ranking.lastOrNull()

                    InfoCard(
                        modifier = Modifier.weight(1f),
                        title = "Más Comprado",
                        value = masComprado?.nombreProducto ?: "-",
                        subValue = masComprado?.totalCant?.let { "${it.toInt()} un." } ?: "",
                        icon = Icons.Default.TrendingUp,
                        color = Color(0xFF4CAF50)
                    )

                    InfoCard(
                        modifier = Modifier.weight(1f),
                        title = "Menos Comprado",
                        value = menosComprado?.nombreProducto ?: "-",
                        subValue = menosComprado?.totalCant?.let { "${it.toInt()} un." } ?: "",
                        icon = Icons.Default.TrendingDown,
                        color = Color(0xFFF44336)
                    )
                }
            }

            // 4. COMPRAS COMPULSIVAS (Detectar si se compró mucho de algo barato/específico)
            // ... dentro de DashboardScreen ...
            val compulsivos = ranking.filter { it.totalCant >= 3 }
            if (compulsivos.isNotEmpty()) {
                val colorNaranja = Color(0xFFFFA500) // 👈 Definimos el naranja manualmente

                item {
                    Text("Alertas de Consumo", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
                items(compulsivos) { prod ->
                    ListItem(
                        headlineContent = { Text(prod.nombreProducto) },
                        supportingContent = { Text("Se compró ${prod.totalCant.toInt()} veces este mes") },
                        leadingContent = { Icon(Icons.Default.Warning, contentDescription = null, tint = colorNaranja) },
                        colors = ListItemDefaults.colors(containerColor = colorNaranja.copy(alpha = 0.1f))
                    )
                }
            }
// ...
        }
    }
}

@Composable
fun CategoryProgressItem(label: String, amount: Double, progress: Float) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 1000)
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Text("$${String.format("%.2f", amount)} (${(progress * 100).toInt()}%)", style = MaterialTheme.typography.bodySmall)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
        )
    }
}

@Composable
fun InfoCard(modifier: Modifier, title: String, value: String, subValue: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp)) {
            Icon(icon, contentDescription = null, tint = color)
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold, maxLines = 1)
            Text(subValue, style = MaterialTheme.typography.labelSmall)
        }
    }
}
