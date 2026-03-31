package com.estebanfb.shopping_list.data.database.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.estebanfb.shopping_list.data.database.entities.CategoryEntity
import com.estebanfb.shopping_list.data.database.entities.ProductEntity

data class CategoriaConProductos(

    @Embedded
    val categoria: CategoryEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "categoryId"
    )
    val productos: List<ProductEntity>
)