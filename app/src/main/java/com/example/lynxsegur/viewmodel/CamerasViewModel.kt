package com.example.lynxsegur.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.lynxsegur.model.CameraInfo

class CamerasViewModel: ViewModel() {
    private val _list = mutableStateListOf<CameraInfo>()
    val list: List<CameraInfo> get() = _list

    private var nextId = 1

    fun addCamera(name: String, local: String){
        if (name.isNotBlank() && local.isNotBlank()){
            _list.add(CameraInfo(id = nextId, name = name, local = local, isOnline = true))
            nextId++
        }
    }

    fun removeCamera(cameraInfo: CameraInfo){
        _list.remove(cameraInfo)
    }
}