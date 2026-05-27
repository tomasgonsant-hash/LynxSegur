package com.example.lynxsegur

import kotlinx.serialization.Serializable

@Serializable
data class CameraInfo(
    val id: Int,
    val name: String,
    val local: String,
    val isOnline: Boolean = true
)
