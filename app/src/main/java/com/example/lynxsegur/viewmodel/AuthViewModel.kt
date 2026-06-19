package com.example.lynxsegur.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lynxsegur.database.AppDatabase
import com.example.lynxsegur.model.UserInfo
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application){
    private val db = AppDatabase.getDatabase(application)
    private val userDao = db.userDao()

    fun register(user: UserInfo, onSuccess: () -> Unit) {
        viewModelScope.launch {
            userDao.insertUser(user)
            onSuccess()
        }
    }

    fun login(email: String, pass: String, onResult: (UserInfo?) -> Unit) {
        viewModelScope.launch {
            val user = userDao.login(email, pass)
            onResult(user)
        }
    }

    fun resetPassword(email: String, newPass: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val rowsAffected = userDao.updatePassword(email, newPass)
            onResult(rowsAffected > 0)
        }
    }
}