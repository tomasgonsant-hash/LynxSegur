package com.example.lynxsegur.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lynxsegur.R
import com.example.lynxsegur.database.AppDatabase
import com.example.lynxsegur.model.AlertInfo
import com.example.lynxsegur.model.CameraInfo
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class CamerasViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val cameraDao = db.cameraDao()

    // ID do utilizador atual. Ao mudar, recarrega as câmaras da BD.
    var currentUserId: Int = -1
        set(value) {
            field = value
            startObserving(value)
        }

    private val _list = mutableStateListOf<CameraInfo>()
    val list: List<CameraInfo> get() = _list

    private var observationJob: Job? = null

    private val alertDao = db.alertDao()

    private fun startObserving(userId: Int) {
        observationJob?.cancel()
        observationJob = viewModelScope.launch {
            cameraDao.getCamerasByUser(userId).collect { cameras ->
                _list.clear()
                _list.addAll(cameras)
            }
        }
    }

    fun addCamera(name: String, local: String) {
        if (name.isNotBlank() && local.isNotBlank() && currentUserId != -1) {
            val cleanArea = local.lowercase().trim()

            if (cleanArea == "entrance door" || cleanArea == "living room" || cleanArea == "backyard") {
                val (vNormal, vFake, vAlert) = when (cleanArea) {
                    "entrance door" -> Triple(R.raw.front, R.raw.front_fake, R.raw.front)
                    "living room" -> Triple(R.raw.inside, R.raw.inside, R.raw.inside_alert)
                    "backyard" -> Triple(R.raw.backdoor, R.raw.backdoor_fake, R.raw.backdoor)
                    else -> return
                }

                val newCamera = CameraInfo(
                    userId = currentUserId,
                    name = name,
                    local = local,
                    videoNormal = vNormal,
                    videoFake = vFake,
                    videoAlert = vAlert,
                    isOnline = true
                )

                // Salva na Base de Dados (Persistência)
                viewModelScope.launch {
                    cameraDao.insertCamera(newCamera)
                }
            }
        }
    }

    fun removeCamera(cameraInfo: CameraInfo) {
        viewModelScope.launch {
            cameraDao.deleteCamera(cameraInfo)
        }
    }

    fun triggerAlarm(camera: CameraInfo, videoRes: Int) {
        if(currentUserId != -1){
            viewModelScope.launch {
                val newAlert = AlertInfo(cameraId = camera.id, userId = currentUserId, cameraName = camera.name, timestamp = System.currentTimeMillis(), status = "PENDING", videoRes = videoRes)
                alertDao.insertAlert(newAlert)
            }
        }
    }
}
