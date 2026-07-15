package com.example.lynxsegur.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Modelo de um evento de alerta de segurança
@Entity(tableName = "alerts")
data class AlertInfo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val cameraId: Int,   // ID da câmara que gerou o alerta
    val userId: Int,     // ID do utilizador proprietário
    val cameraName: String, // Nome da câmara
    val timestamp: Long, // Data e hora do registo
    val status: String,  // Estado da validação
    val videoRes: Int    // Recurso de vídeo associado
)
