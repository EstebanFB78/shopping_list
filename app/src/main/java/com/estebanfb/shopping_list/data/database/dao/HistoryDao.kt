package com.estebanfb.shopping_list.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.estebanfb.shopping_list.data.database.entities.HistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoryDao {
    @Insert
    suspend fun insertHistory(history: HistoryEntity)

    @Query("SELECT * FROM history WHERE tipoLista = 'Supermercado' AND fecha >= :startTime AND fecha <= :endTime")
    fun getMonthlyHistory(startTime: Long, endTime: Long): Flow<List<HistoryEntity>>

    @Query("SELECT categoria, SUM(precio * cantidad) as total FROM history WHERE tipoLista = 'Supermercado' AND fecha >= :startTime AND fecha <= :endTime GROUP BY categoria")
    fun getTotalsByCategory(startTime: Long, endTime: Long): Flow<List<CategoryTotal>>

    @Query("SELECT nombreProducto, SUM(cantidad) as totalCant FROM history WHERE tipoLista = 'Supermercado' AND fecha >= :startTime AND fecha <= :endTime GROUP BY nombreProducto ORDER BY totalCant DESC")
    fun getProductsRanked(startTime: Long, endTime: Long): Flow<List<ProductRank>>

    @Query("DELETE FROM history WHERE fecha < :timestampLimite")
    suspend fun limpiarHistorialAntiguo(timestampLimite: Long)
    @Query("DELETE FROM history WHERE compraId = :compraId")
    suspend fun eliminarDelHistorialPorCompra(compraId: Int)

}

data class CategoryTotal(
    val categoria: String,
    val total: Double
)

data class ProductRank(
    val nombreProducto: String,
    val totalCant: Double
)
