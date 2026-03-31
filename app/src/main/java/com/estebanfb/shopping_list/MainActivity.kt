package com.estebanfb.shopping_list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.*
import com.estebanfb.shopping_list.ui.theme.Shopping_listTheme
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.estebanfb.shopping_list.data.database.AppDatabase

import com.estebanfb.shopping_list.data.repository.ListaRepository
import com.estebanfb.shopping_list.ui.detail.navigation.ShoppingApp
@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val database = AppDatabase.getDatabase(applicationContext)

        val repository = ListaRepository(
            database.listaDao(),
            database.categoryDao(),
            database.productDao(),
            database.comprasDao(),
            database.historyDao(),
            applicationContext
        )
        // 🔹 Chequeo de permisos
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.RECORD_AUDIO),
                0
            )
        }

        enableEdgeToEdge()
        setContent {
            Shopping_listTheme {
                ShoppingApp()
            }
        }
    }
}
