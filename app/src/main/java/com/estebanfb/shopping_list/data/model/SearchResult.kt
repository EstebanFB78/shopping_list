package com.estebanfb.shopping_list.data.model

data class SearchResult(
    val productoNombre: String,
    val precio: Double,
    val nombreLista: String,
    val esElMasBarato: Boolean = false
)