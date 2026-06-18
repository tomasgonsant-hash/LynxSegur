package com.example.lynxsegur.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class UserRole {
    ADMIN, USER
}

@Entity(tableName = "users")
data class UserInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val email: String,
    val password: String,
    val role: UserRole = UserRole.USER
)