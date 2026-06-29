package com.example.lynxsegur.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "cameras")
data class CameraInfo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val name: String,
    val local: String,
    val videoNormal: Int,
    val videoFake: Int,
    val videoAlert: Int,
    val isOnline: Boolean = true
)
