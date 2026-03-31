// C:/flutter/shopping_list/app/src/main/java/com/estebanfb/shopping_list/ui/screens/ComparativeScreen.kt

package com.estebanfb.shopping_list.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.estebanfb.shopping_list.viewmodel.ListaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComparativeScreen(viewModel: ListaViewModel, navController: NavController) {
    val comparativo by viewModel.obtenerComparativoMeses(4).collectAsState(initial = emptyList())
    val maxGasto = comparativo.maxOfOrNull { it.second } ?: 1.0

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Comparativo de Gastos") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text(
                "Gasto por mes (Últimos 4 meses)",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .padding(bottom = 32.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                comparativo.forEach { (mes, total) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$${total.toInt()}", style = MaterialTheme.typography.labelSmall)

                        // Barra
                        Box(
                            modifier = Modifier
                                .width(40.dp)
                                .fillMaxHeight((total / maxGasto).toFloat().coerceAtLeast(0.05f))
                                .background(
                                    color = if (total == maxGasto) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.secondaryContainer,
                                    shape = MaterialTheme.shapes.small
                                )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        // Nombre del mes
                        Text(mes.take(3), fontWeight = FontWeight.Medium)
                    }
                }
            }

            HorizontalDivider()
    LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(comparativo.reversed()) { (mes, total) ->
                    ListItem(
                        headlineContent = { Text(mes, fontWeight = FontWeight.Bold) },
                        trailingContent = { Text("$${String.format("%.2f", total)}", style = MaterialTheme.typography.titleMedium) }
                    )
                }
            }

        }
    }
}