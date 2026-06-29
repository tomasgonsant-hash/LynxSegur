package com.example.lynxsegur.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.lynxsegur.DAO.CameraDao
import com.example.lynxsegur.dao.UserDao
import com.example.lynxsegur.model.UserInfo
import com.example.lynxsegur.model.CameraInfo

@Database(entities = [UserInfo::class, CameraInfo::class], version = 2, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase(){

    abstract fun userDao(): UserDao
    abstract fun cameraDao(): CameraDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "lynx_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}