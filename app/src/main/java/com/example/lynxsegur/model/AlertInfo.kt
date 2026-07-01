package com.example.lynxsegur.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Representação de um evento de alerta de segurança
@Entity(tableName = "alerts")
data class AlertInfo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val cameraId: Int,   // Referência à câmara que gerou o alerta
    val userId: Int,     // Proprietário da câmara
    val cameraName: String,
    val timestamp: Long, // Momento do registo
    val status: String,  // Estado da validação (TRUE, FALSE, PENDING)
    val videoRes: Int    // Recurso de vídeo associado à ocorrência
)
