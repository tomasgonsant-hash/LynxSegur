package com.example.lynxsegur.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.lynxsegur.model.CameraInfo
import kotlinx.coroutines.flow.Flow

// Interface de acesso a dados para a tabela de câmaras
@Dao
interface CameraDao {
    // Obtém todas as câmaras do sistema
    @Query("SELECT * FROM cameras")
    fun getAllCameras(): Flow<List<CameraInfo>>

    // Obtém as câmaras associadas a um utilizador
    @Query("SELECT * FROM cameras WHERE userId = :userId")
    fun getCamerasByUser(userId: Int): Flow<List<CameraInfo>>

    // Regista uma nova câmara
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCamera(camera: CameraInfo)

    // Remove uma câmara
    @Delete
    suspend fun deleteCamera(camera: CameraInfo)

    // Elimina todas as câmaras de um utilizador
    @Query("DELETE FROM cameras WHERE userId = :userId")
    suspend fun deleteCamerasByUser(userId: Int)
}
