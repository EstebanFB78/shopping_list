package com.estebanfb.shopping_list.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "compras",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoriaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["categoriaId"])]
)
data class ComprasEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombreProducto: String,
    val cantidad: String,
    val categoria: String,   // Ejemplo: Lácteos
    val categoriaId: Int,
    val listaId: Int,
    val comprado: Boolean = false,
    val precio: String? = null,
    val tiendaOrigen: String? = null // 👈 NUEVO CAMPO
)
