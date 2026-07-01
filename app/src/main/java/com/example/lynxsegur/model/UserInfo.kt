package com.example.lynxsegur.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tipos de cargos de utilizador na aplicação
enum class UserRole {
    ADMIN, USER
}

// Representação de um utilizador na base de dados
@Entity(tableName = "users")
data class UserInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val email: String,
    val password: String,
    val role: UserRole = UserRole.USER,
    val profileImageUri: String? = null // URI persistente da foto de perfil
)
