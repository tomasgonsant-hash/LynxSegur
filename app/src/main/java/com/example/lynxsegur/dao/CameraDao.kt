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
    // Obtém todas as câmaras registadas no sistema
    @Query("SELECT * FROM cameras")
    fun getAllCameras(): Flow<List<CameraInfo>>

    // Obtém o fluxo de câmaras associadas a um utilizador específico
    @Query("SELECT * FROM cameras WHERE userId = :userId")
    fun getCamerasByUser(userId: Int): Flow<List<CameraInfo>>

    // Regista uma nova câmara ou substitui se já existir
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCamera(camera: CameraInfo)

    // Remove uma câmara individual
    @Delete
    suspend fun deleteCamera(camera: CameraInfo)

    // Remove todas as câmaras de um utilizador (limpeza de conta)
    @Query("DELETE FROM cameras WHERE userId = :userId")
    suspend fun deleteCamerasByUser(userId: Int)
}
