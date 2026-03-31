package com.estebanfb.shopping_list.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.estebanfb.shopping_list.data.database.entities.ComprasEntity
import kotlinx.coroutines.flow.Flow

/**
 * DTO para la búsqueda global de productos.
 */
data class SearchResultRaw(
    val productoNombre: String,
    val precio: String?,
    val nombreLista: String
)

/**
 * DTO para la funcionalidad de Lista Inteligente.
 */
data class ProductoMasBarato(
    val nombreProducto: String,
    val cantidad: String,
    val categoria: String,
    val categoriaId: Int,
    val precio: String?,
    val nombreTienda: String // 👈 Agregamos el nombre de la tienda/lista original
)

@Dao
interface ComprasDao {

    @Query("SELECT * FROM compras WHERE categoriaId = :catId")
    fun obtenerCompras(catId: Int): Flow<List<ComprasEntity>>

    @Update
    suspend fun actualizarCompra(compra: ComprasEntity)

    @Query("SELECT * FROM compras")
    suspend fun obtenerTodasLasComprasSync(): List<ComprasEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarCompra(compra: ComprasEntity)

    @Query("SELECT * FROM compras WHERE listaId = :listaId")
    fun obtenerComprasPorLista(listaId: Int): Flow<List<ComprasEntity>>

    @Query("DELETE FROM compras WHERE nombreProducto = :nombre AND categoriaId = :catId")
    suspend fun eliminarCompraPorNombreYCat(nombre: String, catId: Int)

    @Query("""
        SELECT c.nombreProducto as productoNombre, c.precio, l.nombre as nombreLista 
        FROM compras c 
        INNER JOIN listas l ON c.listaId = l.id 
        WHERE c.nombreProducto LIKE '%' || :query || '%' AND c.precio IS NOT NULL
    """)
    fun buscarProductoGlobal(query: String): Flow<List<SearchResultRaw>>

    /**
     * CONSULTA PARA LISTA INTELIGENTE (MEJORADA)
     * Traemos también el nombre de la lista (tienda) donde se encontró el precio más bajo.
     */

  /*  @Query("""
    SELECT 
        c.nombreProducto, 
        c.cantidad, 
        c.categoria, 
        c.categoriaId, 
        MIN(CAST(REPLACE(c.precio, ',', '.') AS REAL)) as precio,
        COALESCE(c.tiendaOrigen, l.nombre) as nombreTienda -- 👈 ESTE ES EL CAMBIO CLAVE
    FROM compras c
    INNER JOIN listas l ON c.listaId = l.id
    WHERE l.tipo = :tipoLista AND c.precio IS NOT NULL AND c.precio != ''
    GROUP BY c.nombreProducto 
""")*/
    @Query("""
    SELECT 
        c.nombreProducto, 
        c.cantidad, 
        c.categoria, 
        c.categoriaId, 
        MIN(CAST(REPLACE(c.precio, ',', '.') AS REAL)) as precio,
        l.nombre as nombreTienda 
    FROM compras c
    INNER JOIN listas l ON c.listaId = l.id
    WHERE l.tipo = :tipoLista AND c.precio IS NOT NULL AND c.precio != ''
    GROUP BY c.nombreProducto 
""")

    suspend fun obtenerProductosMasBaratosPorTipo(tipoLista: String): List<ProductoMasBarato>
}
