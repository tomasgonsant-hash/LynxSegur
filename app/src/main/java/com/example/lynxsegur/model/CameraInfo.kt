package com.example.lynxsegur.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

// Modelo de uma câmara de segurança registada
@Serializable
@Entity(tableName = "cameras")
data class CameraInfo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,       // Utilizador proprietário
    val name: String,      // Identificação personalizada
    val local: String,     // Localização física
    val videoNormal: Int,  // Recurso de vídeo padrão
    val videoFake: Int,    // Recurso de vídeo simulado
    val videoAlert: Int,   // Recurso de vídeo de alerta
    val isOnline: Boolean = true // Estado da ligação
)
