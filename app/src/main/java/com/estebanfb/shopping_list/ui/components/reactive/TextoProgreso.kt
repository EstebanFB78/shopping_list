package com.estebanfb.shopping_list.ui.components.reactive

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.estebanfb.shopping_list.viewmodel.ListaViewModel

@Composable
fun TextoProgreso(viewModel: ListaViewModel, categoriaId: Int) {
    // Escuchamos el progreso desde el ViewModel
    val progreso by viewModel.obtenerProgresoCategoria(categoriaId)
        .collectAsState(initial = Pair(0, 0))

    val (comprados, totales) = progreso

    if (totales > 0) {
        val esCompleto = comprados == totales

        Text(
            text = if (esCompleto) "$totales/$comprados ¡Completado! 🎉" else "$totales/$comprados",
            style = MaterialTheme.typography.bodySmall,
            color = if (esCompleto) androidx.compose.ui.graphics.Color(0xFF4CAF50) else MaterialTheme.colorScheme.secondary,
            fontWeight = if (esCompleto) androidx.compose.ui.text.font.FontWeight.Bold else androidx.compose.ui.text.font.FontWeight.Normal
        )
    }
}