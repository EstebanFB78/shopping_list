package com.estebanfb.shopping_list.data.database.dao

import androidx.room.*
import com.estebanfb.shopping_list.data.database.entities.ListaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ListaDao {

    @Query("SELECT * FROM listas ORDER BY nombre ASC")
    fun obtenerListas(): Flow<List<ListaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarLista(lista: ListaEntity): Long

    @Update
    suspend fun actualizarLista(lista: ListaEntity)

    @Delete
    suspend fun eliminarLista(lista: ListaEntity)

    @Query("SELECT * FROM listas WHERE id = :id LIMIT 1")
    suspend fun obtenerListaPorId(id: Int): ListaEntity?

    @Query("SELECT * FROM listas WHERE id = :id LIMIT 1")
    fun obtenerListaFlow(id: Int): Flow<ListaEntity?>

    @Query("SELECT * FROM listas WHERE nombre = :nombre LIMIT 1")
    suspend fun obtenerListaPorNombre(nombre: String): ListaEntity?

    @Update
    suspend fun updateLista(lista: ListaEntity)
    @Query("SELECT * FROM listas")
    suspend fun obtenerListasSync(): List<ListaEntity>
    @Query("SELECT * FROM listas WHERE nombre LIKE :nombre || '%'")
    suspend fun obtenerListasSimilares(nombre: String): List<ListaEntity>
}
