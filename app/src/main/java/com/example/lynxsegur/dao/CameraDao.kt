package com.example.lynxsegur.DAO

import android.graphics.Camera
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.lynxsegur.model.CameraInfo
import kotlinx.coroutines.flow.Flow

@Dao
interface CameraDao {
    @Query("SELECT * FROM cameras")
    fun getAllCameras(): Flow<List<CameraInfo>>

    @Query("SELECT * FROM cameras WHERE userId = :userId")
    fun getCamerasByUser(userId: Int): Flow<List<CameraInfo>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCamera(camera: CameraInfo)

    @Delete
    suspend fun deleteCamera(camera: CameraInfo)
}