package com.example.lynxsegur.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.lynxsegur.model.AlertInfo
import kotlinx.coroutines.flow.Flow

// Interface de acesso a dados para a tabela de alertas
@Dao
interface AlertDao {
    // Regista um novo alerta de segurança
    @Insert
    suspend fun insertAlert(alert: AlertInfo)

    // Obtém o fluxo de alertas de um utilizador específico ordenado por data
    @Query("SELECT * FROM alerts WHERE userId = :userId ORDER BY timestamp DESC")
    fun getAlertsByUser(userId: Int): Flow<List<AlertInfo>>

    // Obtém todos os alertas do sistema (utilizado por administradores)
    @Query("SELECT * FROM alerts ORDER BY timestamp DESC")
    fun getAllAlerts(): Flow<List<AlertInfo>>

    // Atualiza o estado de um alerta (TRUE, FALSE ou PENDING)
    @Query("UPDATE alerts SET status = :newStatus WHERE id = :alertId")
    suspend fun updateAlertStatus(alertId: Int, newStatus: String)

    // Recupera os dados de um alerta específico
    @Query("SELECT * FROM alerts WHERE id = :alertId")
    suspend fun getAlertById(alertId: Int): AlertInfo?

    // Elimina todos os alertas de um utilizador (limpeza de conta)
    @Query("DELETE FROM alerts WHERE userId = :userId")
    suspend fun deleteAlertsByUser(userId: Int)

    // Elimina alertas marcados como falsos de um utilizador específico
    @Query("DELETE FROM alerts WHERE userId = :userId AND status = 'FALSE'")
    suspend fun deleteFalseAlertsByUser(userId: Int)

    // Elimina todos os alertas marcados como falsos no sistema (Admin)
    @Query("DELETE FROM alerts WHERE status = 'FALSE'")
    suspend fun deleteAllFalseAlerts()
}
