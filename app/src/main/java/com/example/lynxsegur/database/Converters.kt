package com.example.lynxsegur.database

import androidx.room.TypeConverter
import com.example.lynxsegur.model.UserRole

// Conversores de tipos para permitir que o Room guarde objetos complexos (ex: Enums)
class Converters {
    // Converte o cargo (Enum) para uma String para guardar na BD
    @TypeConverter
    fun fromUserRole(role: UserRole): String {
        return role.name
    }

    // Converte a String da BD de volta para o Enum UserRole
    @TypeConverter
    fun toUserRole(role: String): UserRole {
        return UserRole.valueOf(role)
    }
}
