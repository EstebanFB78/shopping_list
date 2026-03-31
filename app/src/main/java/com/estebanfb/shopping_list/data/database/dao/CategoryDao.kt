package com.estebanfb.shopping_list.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.estebanfb.shopping_list.data.database.entities.CategoryEntity
import com.estebanfb.shopping_list.data.database.entities.ComprasEntity
import com.estebanfb.shopping_list.data.database.entities.ProductEntity // CORRECT
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {

    @Query("SELECT * FROM categories")
    fun getAll(): Flow<List<CategoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(category: CategoryEntity): Long

    @Delete
    suspend fun delete(category: CategoryEntity)

    @Query("SELECT * FROM categories WHERE listaId = :listaId")
    fun getCategoriasDeLista(listaId: Int): Flow<List<CategoryEntity>>

    // 👈 NUEVO: Para duplicar listas (Síncrono/One-shot)
    @Query("SELECT * FROM categories WHERE listaId = :listaId")
    suspend fun getCategoriasDeListaSync(listaId: Int): List<CategoryEntity>

    @Query("SELECT * FROM compras WHERE listaId = :listaId")
    fun obtenerComprasPorLista(listaId: Int): Flow<List<ComprasEntity>>
    @Query("SELECT * FROM products WHERE categoryId = :categoryId")
    suspend fun getProductsByCategorySync(categoryId: Int): List<ProductEntity>


}
