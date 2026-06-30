package com.example.lynxsegur.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.lynxsegur.model.AlertInfo
import kotlinx.coroutines.flow.Flow

@Dao
interface AlertDao {
    @Insert
    suspend fun insertAlert(alert: AlertInfo)

    @Query("SELECT * FROM alerts WHERE userId = :userId ORDER BY timestamp DESC")
    fun getAlertsByUser(userId: Int): Flow<List<AlertInfo>>

    @Query("UPDATE alerts SET status = :newStatus WHERE id = :alertId")
    suspend fun updateAlertStatus(alertId: Int, newStatus: String)

    @Query("SELECT * FROM alerts WHERE id = :alertId")
    suspend fun getAlertById(alertId: Int): AlertInfo?
}