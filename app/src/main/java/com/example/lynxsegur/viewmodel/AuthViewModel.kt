package com.example.lynxsegur.viewmodel

import android.app.Application
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lynxsegur.database.AppDatabase
import com.example.lynxsegur.model.UserInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

// ViewModel responsável pela gestão de autenticação e dados do utilizador
class AuthViewModel(application: Application) : AndroidViewModel(application){
    private val db = AppDatabase.getDatabase(application)
    private val userDao = db.userDao()

    // Estado que armazena o utilizador atualmente logado
    var currentUser by mutableStateOf<UserInfo?>(null)

    // Efetua o registo de um novo utilizador e inicia a sessão
    fun register(user: UserInfo, onSuccess: (UserInfo) -> Unit) {
        viewModelScope.launch {
            val id = userDao.insertUser(user)
            val newUser = user.copy(id = id.toInt())
            currentUser = newUser
            onSuccess(newUser)
        }
    }

    // Tenta validar as credenciais de login
    fun login(email: String, pass: String, onResult: (UserInfo?) -> Unit) {
        viewModelScope.launch {
            val user = userDao.login(email, pass)
            currentUser = user
            onResult(user)
        }
    }

    // Atualiza a foto de perfil, copiando o ficheiro para o armazenamento interno da app
    fun updateProfileImage(uriString: String) {
        val user = currentUser ?: return
        val context = getApplication<Application>().applicationContext
        
        viewModelScope.launch {
            val internalUri = withContext(Dispatchers.IO) {
                try {
                    val uri = Uri.parse(uriString)
                    val inputStream = context.contentResolver.openInputStream(uri)
                    // Cria um ficheiro permanente na pasta privada da aplicação
                    val file = File(context.filesDir, "profile_${user.id}.jpg")
                    val outputStream = FileOutputStream(file)
                    
                    inputStream?.use { input ->
                        outputStream.use { output ->
                            input.copyTo(output)
                        }
                    }
                    Uri.fromFile(file).toString()
                } catch (e: Exception) {
                    e.printStackTrace()
                    uriString // Fallback para a URI original se a cópia falhar
                }
            }
            
            // Grava o novo caminho na base de dados
            userDao.updateProfileImage(user.id, internalUri)
            // Atualiza o estado na memória
            currentUser = userDao.getUserById(user.id)
        }
    }

    // Elimina permanentemente a conta e todos os dados associados
    fun deleteAccount(onDeleted: () -> Unit) {
        val userId = currentUser?.id ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                // Elimina dados relacionados para manter integridade
                db.cameraDao().deleteCamerasByUser(userId)
                db.alertDao().deleteAlertsByUser(userId)
                // Elimina o utilizador
                userDao.deleteUser(userId)
            }
            // Limpa a sessão
            currentUser = null
            onDeleted()
        }
    }

    // Atualiza o endereço de e-mail do utilizador
    fun updateEmail(newEmail: String, onResult: (Boolean) -> Unit) {
        val user = currentUser ?: return
        viewModelScope.launch {
            val rows = userDao.updateEmail(user.id, newEmail)
            if (rows > 0) {
                currentUser = userDao.getUserById(user.id)
                onResult(true)
            } else {
                onResult(false)
            }
        }
    }

    // Atualiza a palavra-passe do utilizador logado
    fun changePassword(newPass: String, onResult: (Boolean) -> Unit) {
        val user = currentUser ?: return
        viewModelScope.launch {
            val rows = userDao.updatePasswordById(user.id, newPass)
            if (rows > 0) {
                currentUser = userDao.getUserById(user.id)
                onResult(true)
            } else {
                onResult(false)
            }
        }
    }

    // Recuperação de palavra-passe através do e-mail
    fun resetPassword(email: String, newPass: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val rowsAffected = userDao.updatePassword(email, newPass)
            onResult(rowsAffected > 0)
        }
    }
}
