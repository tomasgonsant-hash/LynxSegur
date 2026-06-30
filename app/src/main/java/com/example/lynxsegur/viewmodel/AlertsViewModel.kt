package com.example.lynxsegur.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lynxsegur.database.AppDatabase
import com.example.lynxsegur.model.AlertInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.SharingStarted

class AlertsViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val alertDao = db.alertDao()

    var currentUserId = -1
        set(value) {
            field = value
            _userIdFlow.value = value
        }
    private val _userIdFlow = MutableStateFlow(-1)

    val alertsList: StateFlow<List<AlertInfo>> = _userIdFlow
        .flatMapLatest { userId -> alertDao.getAlertsByUser(userId) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),emptyList())

    var activeAlert by mutableStateOf<AlertInfo?>(null)

    fun selectAlert(alertId: Int){
        viewModelScope.launch {
            activeAlert = alertDao.getAlertById(alertId)
        }
    }

    fun resolveAlert(alertId: Int, isTrue: Boolean){
        val newStatus = if (isTrue) "TRUE" else "FALSE"
        viewModelScope.launch {
            alertDao.updateAlertStatus(alertId, newStatus)
            activeAlert = null
        }
    }
}