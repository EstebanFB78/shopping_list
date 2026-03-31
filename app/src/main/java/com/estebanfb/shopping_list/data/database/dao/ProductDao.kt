package com.estebanfb.shopping_list.data.database.dao

import androidx.room.*
import com.estebanfb.shopping_list.data.database.entities.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    @Query("SELECT * FROM products WHERE categoryId = :categoryId")
    fun getProductsByCategory(categoryId: Int): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE categoryId = :categoryId")
    suspend fun getProductsByCategorySync(categoryId: Int): List<ProductEntity>

    @Query("SELECT * FROM products WHERE id = :id")
    suspend fun obtenerProductoPorId(id: Int): ProductEntity?

    @Insert
    suspend fun insert(product: ProductEntity)

    @Update
    suspend fun update(product: ProductEntity)

    @Delete
    suspend fun delete(product: ProductEntity)
}
