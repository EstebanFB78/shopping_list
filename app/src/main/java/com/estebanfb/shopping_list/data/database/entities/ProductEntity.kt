package com.estebanfb.shopping_list.data.database.entities
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,



    val name: String,

    val quantity: String,

    val categoryId: Int,

    val comprado: Boolean = false,

    val price: String? = null

)