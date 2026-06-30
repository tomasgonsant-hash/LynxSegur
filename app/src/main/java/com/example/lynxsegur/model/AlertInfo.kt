package com.example.lynxsegur.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "alerts")
data class AlertInfo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val cameraId: Int,
    val userId: Int,
    val cameraName: String,
    val timestamp: Long,
    val status: String,
    val videoRes: Int
)
