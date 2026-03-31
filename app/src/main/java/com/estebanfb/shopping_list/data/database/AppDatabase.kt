package com.estebanfb.shopping_list.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.estebanfb.shopping_list.data.database.dao.CategoryDao
import com.estebanfb.shopping_list.data.database.dao.ComprasDao
import com.estebanfb.shopping_list.data.database.dao.ListaDao
import com.estebanfb.shopping_list.data.database.dao.ProductDao
import com.estebanfb.shopping_list.data.database.dao.HistoryDao
import com.estebanfb.shopping_list.data.database.entities.CategoryEntity
import com.estebanfb.shopping_list.data.database.entities.ComprasEntity
import com.estebanfb.shopping_list.data.database.entities.ListaEntity
import com.estebanfb.shopping_list.data.database.entities.ProductEntity
import com.estebanfb.shopping_list.data.database.entities.HistoryEntity

@Database(
    entities = [

        ListaEntity::class,
        CategoryEntity::class,
        ProductEntity::class,
        ComprasEntity::class,
        HistoryEntity::class
    ],
    version = 11
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun listaDao(): ListaDao
    abstract fun categoryDao(): CategoryDao
    abstract fun productDao(): ProductDao
    abstract fun comprasDao(): ComprasDao
    abstract fun historyDao(): HistoryDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "shopping_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
