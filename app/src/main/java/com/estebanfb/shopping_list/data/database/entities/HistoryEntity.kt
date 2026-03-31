package com.estebanfb.shopping_list.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "history")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val compraId: Int,
    val nombreProducto: String,
    val cantidad: Double,
    val precio: Double,
    val categoria: String,
    val tienda: String?,
    val fecha: Long,
    val tipoLista: String
)
