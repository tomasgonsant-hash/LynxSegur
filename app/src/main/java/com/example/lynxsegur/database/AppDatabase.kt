package com.example.lynxsegur.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.lynxsegur.dao.AlertDao
import com.example.lynxsegur.dao.CameraDao
import com.example.lynxsegur.dao.UserDao
import com.example.lynxsegur.model.AlertInfo
import com.example.lynxsegur.model.UserInfo
import com.example.lynxsegur.model.CameraInfo

// Definição da base de dados Room para persistência de dados local
@Database(entities = [UserInfo::class, CameraInfo::class, AlertInfo::class], version = 4, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase(){

    // Métodos abstratos para obter os DAOs
    abstract fun userDao(): UserDao
    abstract fun cameraDao(): CameraDao
    abstract fun alertDao(): AlertDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // Padrão Singleton para garantir uma única instância da base de dados
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "lynx_database"
                )
                    // Permite que a base de dados seja reiniciada se o esquema mudar
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
