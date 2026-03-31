package com.estebanfb.shopping_list.data.database.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.estebanfb.shopping_list.data.database.entities.ListaEntity
import com.estebanfb.shopping_list.data.database.entities.CategoryEntity

data class ListaConCategorias(

    @Embedded
    val lista: ListaEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "listaId"
    )
    val categorias: List<CategoryEntity>
)