package com.example.lynxsegur.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Cargos de utilizador na aplicação
enum class UserRole {
    ADMIN, USER
}

// Modelo de um utilizador na base de dados
@Entity(tableName = "users")
data class UserInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,                    // ID único do utilizador
    val email: String,                  // Email de login
    val password: String,               // Palavra-passe
    val role: UserRole = UserRole.USER, // Cargo do utilizador
    val profileImageUri: String? = null // URI persistente da foto de perfil
)
