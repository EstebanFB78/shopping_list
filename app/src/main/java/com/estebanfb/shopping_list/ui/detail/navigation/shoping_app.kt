package com.estebanfb.shopping_list.ui.detail.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.platform.LocalContext

import com.estebanfb.shopping_list.ui.screens.CategoriasScreen
import com.estebanfb.shopping_list.ui.screens.ListaDetailScreen
import com.estebanfb.shopping_list.ui.screens.DeComprasScreen
import com.estebanfb.shopping_list.ui.main_screen.MainScreen

import com.estebanfb.shopping_list.viewmodel.ListaViewModel
import com.estebanfb.shopping_list.viewmodel.ListaViewModelFactory

import com.estebanfb.shopping_list.data.database.AppDatabase
import com.estebanfb.shopping_list.data.repository.ListaRepository
import com.estebanfb.shopping_list.ui.screens.ComparativeScreen
import com.estebanfb.shopping_list.ui.screens.DashboardScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ShoppingApp() {
    val context = LocalContext.current
    val database = AppDatabase.getDatabase(context)

    val repository = ListaRepository(
        database.listaDao(),
        database.categoryDao(),
        database.productDao(),
        database.comprasDao(),
        database.historyDao(),
        context // <-- Pasamos el contexto al repositorio
    )

    val factory = ListaViewModelFactory(repository)
    val viewModel: ListaViewModel = viewModel(factory = factory)
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "main"
    ) {
        // 1. PANTALLA PRINCIPAL (Listas)
        composable("main") {
            MainScreen(viewModel, navController)
        }

        // 2. CATEGORIAS DE UNA LISTA
        composable("categorias/{listaId}/{tipoLista}/{nombeCategoria}") { backStackEntry ->
            val listaId = backStackEntry.arguments?.getString("listaId")?.toInt() ?: 0
            val tipoLista = backStackEntry.arguments?.getString("tipoLista") ?: ""
            CategoriasScreen(
                viewModel = viewModel,
                listaId = listaId,
                navController = navController,
                tipoLista = tipoLista,
              //  nombreCategoria = nombreCategoria // 👈 Aquí puedes pasar un objeto Categoria real si lo necesitas
            )
        }

        // Cambia la ruta 3 para incluir {tipoLista}
        composable("detail/{listaId}/{categoriaId}/{nombreCategoria}/{tipoLista}") { backStackEntry ->
            val listaId = backStackEntry.arguments?.getString("listaId")?.toInt() ?: 0
            val categoriaId = backStackEntry.arguments?.getString("categoriaId")?.toInt() ?: 0
            val nombreCategoria = backStackEntry.arguments?.getString("nombreCategoria") ?: ""
            val tipoLista = backStackEntry.arguments?.getString("tipoLista") ?: "" // 👈 Extraer tipo

            ListaDetailScreen(
                viewModel = viewModel,
                listaId = listaId,
                categoriaId = categoriaId,
                nombreCategoria = nombreCategoria,
                tipoLista = tipoLista, // 👈 Pasarlo a la pantalla
                navController = navController
            )
        }

        // 4. EJECUCIÓN DE COMPRA - TODA LA LISTA
        composable("comprar/{listaId}/{tipoLista}") { backStackEntry ->
            val listaId = backStackEntry.arguments?.getString("listaId")?.toInt() ?: 0
            val tipoLista = backStackEntry.arguments?.getString("tipoLista") ?: ""
            DeComprasScreen(
                viewModel = viewModel,
                id = listaId,
                esPorCategoria = false,
                tipoLista = tipoLista,
                navController = navController
            )
        }

        // 5. EJECUCIÓN DE COMPRA - SOLO UNA CATEGORÍA
        composable("comprar_categoria/{categoriaId}/{tipoLista}") { backStackEntry ->
            val catId = backStackEntry.arguments?.getString("categoriaId")?.toInt() ?: 0
            val tipoLista = backStackEntry.arguments?.getString("tipoLista") ?: ""
            DeComprasScreen(
                viewModel = viewModel,
                id = catId,
                esPorCategoria = true,
                tipoLista = tipoLista,
                navController = navController,

            )
        }

        // En ShopingApp.kt
        composable("dashboard") {
            DashboardScreen(viewModel, navController)
        }
        // Dentro de NavHost en ShoppingApp.kt
        composable("comparativo") {
            ComparativeScreen(viewModel, navController)
        }
    }
}
