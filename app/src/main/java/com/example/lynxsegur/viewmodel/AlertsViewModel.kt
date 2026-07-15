package com.example.lynxsegur.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lynxsegur.database.AppDatabase
import com.example.lynxsegur.model.AlertInfo
import com.example.lynxsegur.model.UserRole
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine

// ViewModel responsável pela gestão da lista e estado dos alertas
class AlertsViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application) // Instância da base de dados
    private val alertDao = db.alertDao()                   // DAO para operações de alertas

    // ID do utilizador atual para filtragem de alertas
    var currentUserId = -1 // ID do utilizador logado
        set(value) {
            field = value
            _userIdFlow.value = value
        }
    private val _userIdFlow = MutableStateFlow(-1) // Flow interno para reatividade do ID

    // Cargo do utilizador para determinar permissões de visualização
    var userRole: UserRole = UserRole.USER // Cargo para controlo de acesso
        set(value) {
            field = value
            _userRoleFlow.value = value
        }
    private val _userRoleFlow = MutableStateFlow(UserRole.USER) // Flow interno para reatividade do cargo

    // Lista de alertas que se ajusta conforme o utilizador e o seu cargo
    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val alertsList: StateFlow<List<AlertInfo>> = combine(_userIdFlow, _userRoleFlow) { userId, role ->
        userId to role
    }.flatMapLatest { (userId, role) ->
        // Administradores veem todos os alertas, utilizadores comuns apenas os seus
        if (role == UserRole.ADMIN) {
            alertDao.getAllAlerts()
        } else {
            alertDao.getAlertsByUser(userId)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Alerta que está a ser visualizado em detalhe no momento
    var activeAlert by mutableStateOf<AlertInfo?>(null) // Alerta selecionado para detalhe

    // Seleciona um alerta para exibição
    fun selectAlert(alertId: Int){
        viewModelScope.launch {
            activeAlert = alertDao.getAlertById(alertId)
        }
    }

    // Marca um alerta como Verdadeiro ou Falso e limpa a seleção
    fun resolveAlert(alertId: Int, isTrue: Boolean){
        val newStatus = if (isTrue) "TRUE" else "FALSE"
        viewModelScope.launch {
            alertDao.updateAlertStatus(alertId, newStatus)
            activeAlert = null
        }
    }

    // Elimina todos os alertas marcados como falsos (respeitando o cargo)
    fun clearFalseAlerts() {
        viewModelScope.launch {
            if (userRole == UserRole.ADMIN) {
                // Admin limpa alertas falsos do sistema
                alertDao.deleteAllFalseAlerts()
            } else if (currentUserId != -1) {
                // Utilizador limpa apenas os seus alertas falsos
                alertDao.deleteFalseAlertsByUser(currentUserId)
            }
        }
    }
}
