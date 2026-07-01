package com.example.lynxsegur.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

// Representação de uma câmara de segurança registada
@Serializable
@Entity(tableName = "cameras")
data class CameraInfo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,       // Utilizador proprietário
    val name: String,      // Identificação personalizada
    val local: String,     // Localização física (ex: Entrada)
    val videoNormal: Int,  // ID do recurso de vídeo padrão
    val videoFake: Int,    // ID do recurso de vídeo simulado
    val videoAlert: Int,   // ID do recurso de vídeo de alerta real
    val isOnline: Boolean = true
)
