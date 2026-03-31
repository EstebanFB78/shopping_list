package com.estebanfb.shopping_list.data.repository

import android.content.Context
import com.estebanfb.shopping_list.data.database.dao.ProductoMasBarato
import com.estebanfb.shopping_list.data.database.dao.SearchResultRaw
import com.estebanfb.shopping_list.data.database.dao.ListaDao
import com.estebanfb.shopping_list.data.database.dao.CategoryDao
import com.estebanfb.shopping_list.data.database.dao.ComprasDao
import com.estebanfb.shopping_list.data.database.dao.ProductDao
import com.estebanfb.shopping_list.data.database.dao.HistoryDao
import com.estebanfb.shopping_list.data.database.dao.CategoryTotal
import com.estebanfb.shopping_list.data.database.dao.ProductRank

import com.estebanfb.shopping_list.data.database.entities.ListaEntity
import com.estebanfb.shopping_list.data.database.entities.CategoryEntity
import com.estebanfb.shopping_list.data.database.entities.ComprasEntity
import com.estebanfb.shopping_list.data.database.entities.ProductEntity
import com.estebanfb.shopping_list.data.database.entities.HistoryEntity

import kotlinx.coroutines.flow.Flow

class ListaRepository(
    private val listaDao: ListaDao,
    private val categoryDao: CategoryDao,
    private val productDao: ProductDao,
    private val comprasDao: ComprasDao,
    private val historyDao: HistoryDao,
    private val context: Context
) {

    fun obtenerListas(): Flow<List<ListaEntity>> = listaDao.obtenerListas()
    suspend fun insertarLista(lista: ListaEntity): Long = listaDao.insertarLista(lista)
    suspend fun eliminarLista(lista: ListaEntity) = listaDao.eliminarLista(lista)
    suspend fun actualizarLista(lista: ListaEntity) = listaDao.updateLista(lista)


    suspend fun obtenerListaPorId(id: Int): ListaEntity? = listaDao.obtenerListaPorId(id)

    fun obtenerListaFlow(id: Int): Flow<ListaEntity?> = listaDao.obtenerListaFlow(id)

   suspend fun obtenerProductosSincrono(categoryId: Int): List<ProductEntity> = productDao.getProductsByCategorySync(categoryId)
   suspend fun obtenerCategoriasSincrono(listaId: Int): List<CategoryEntity> {
        return categoryDao.getCategoriasDeListaSync(listaId)
    }
    fun obtenerCategorias(listaId: Int): Flow<List<CategoryEntity>> = categoryDao.getCategoriasDeLista(listaId)
    suspend fun insertarCategoria(category: CategoryEntity): Long = categoryDao.insert(category)
    suspend fun eliminarCategoria(category: CategoryEntity) = categoryDao.delete(category)

    fun obtenerProductos(categoryId: Int): Flow<List<ProductEntity>> = productDao.getProductsByCategory(categoryId)
    suspend fun insertarProducto(producto: ProductEntity) = productDao.insert(producto)
    suspend fun eliminarProducto(producto: ProductEntity) = productDao.delete(producto)
    suspend fun actualizarProducto(product: ProductEntity) = productDao.update(product)
    suspend fun obtenerProductoPorId(id: Int): ProductEntity? = productDao.obtenerProductoPorId(id)

    suspend fun insertarCompra(compra: ComprasEntity) = comprasDao.insertarCompra(compra)
    fun obtenerCompras(categoriaId: Int): Flow<List<ComprasEntity>> = comprasDao.obtenerCompras(categoriaId)
    suspend fun obtenerTodasLasCompras(): List<ComprasEntity> = comprasDao.obtenerTodasLasComprasSync()
    suspend fun actualizarCompra(compra: ComprasEntity) = comprasDao.actualizarCompra(compra)
    fun obtenerComprasPorLista(listaId: Int): Flow<List<ComprasEntity>> = comprasDao.obtenerComprasPorLista(listaId)
    suspend fun eliminarCompraPorNombreYCat(nombre: String, catId: Int) = comprasDao.eliminarCompraPorNombreYCat(nombre, catId)

    fun buscarProducto(query: String): Flow<List<SearchResultRaw>> = comprasDao.buscarProductoGlobal(query)
    suspend fun obtenerProductosMasBaratos(tipoLista: String): List<ProductoMasBarato> {
        return comprasDao.obtenerProductosMasBaratosPorTipo(tipoLista)
    }

    suspend fun insertarHistorial(history: HistoryEntity) = historyDao.insertHistory(history)
    suspend fun eliminarDelHistorialPorCompra(compraId: Int) = historyDao.eliminarDelHistorialPorCompra(compraId)
    fun obtenerTotalesPorCategoria(startTime: Long, endTime: Long): Flow<List<CategoryTotal>> = historyDao.getTotalsByCategory(startTime, endTime)
    fun obtenerProductosRanking(startTime: Long, endTime: Long): Flow<List<ProductRank>> = historyDao.getProductsRanked(startTime, endTime)
    suspend fun limpiarHistorialAntiguo(limite: Long) = historyDao.limpiarHistorialAntiguo(limite)

    fun getSharedPreferences(): android.content.SharedPreferences {
        return context.getSharedPreferences("wallet_prefs", Context.MODE_PRIVATE)
    }
    suspend fun obtenerListasSimilares(nombre: String): List<ListaEntity> {
        return listaDao.obtenerListasSimilares(nombre)
    }


}
