package com.example.lynxsegur.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.lynxsegur.model.UserInfo

// Interface de acesso a dados para a tabela de utilizadores
@Dao
interface UserDao {
    // Insere um novo utilizador e retorna o seu ID gerado
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserInfo): Long

    // Procura um utilizador com base nas credenciais de login
    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    suspend fun login(email: String, password: String): UserInfo?

    // Atualiza a password com base no e-mail (recuperação)
    @Query("UPDATE users SET password = :newPassword WHERE email = :email")
    suspend fun updatePassword(email: String, newPassword: String): Int

    // Atualiza a password diretamente pelo ID do utilizador
    @Query("UPDATE users SET password = :newPassword WHERE id = :userId")
    suspend fun updatePasswordById(userId: Int, newPassword: String): Int

    // Altera o e-mail de uma conta existente
    @Query("UPDATE users SET email = :newEmail WHERE id = :userId")
    suspend fun updateEmail(userId: Int, newEmail: String): Int

    // Recupera todos os dados de um utilizador pelo seu ID
    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUserById(id: Int): UserInfo?

    // Atualiza o caminho da imagem de perfil
    @Query("UPDATE users SET profileImageUri = :uri WHERE id = :userId")
    suspend fun updateProfileImage(userId: Int, uri: String)

    // Elimina permanentemente um utilizador do sistema
    @Query("DELETE FROM users WHERE id = :userId")
    suspend fun deleteUser(userId: Int): Int
}
