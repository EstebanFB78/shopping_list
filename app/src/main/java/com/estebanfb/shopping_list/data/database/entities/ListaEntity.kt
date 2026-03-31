package com.estebanfb.shopping_list.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "listas")
data class ListaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val tipo: String,
    val completa: Boolean = false,
    val archivada: Boolean = false
)
