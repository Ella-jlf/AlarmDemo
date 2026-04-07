package com.alarm.demo.presentation.main

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alarm.demo.domain.usecase.GetPhotoUseCase
import com.alarm.demo.domain.usecase.SavePhotoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import java.io.File

class PhotoViewModel() : ContainerHost<PhotoState, PhotoSideEffect>, ViewModel() {

    override val container: Container<PhotoState, PhotoSideEffect>
        get() = container<PhotoState, PhotoSideEffect>(PhotoState())

    private val _state = MutableStateFlow(PhotoState())
    val state = _state.asStateFlow()

    fun process(intent: PhotoIntent) {

        when (intent) {

            PhotoIntent.LoadPhotos -> loadPhotos()

            is PhotoIntent.Search -> search(intent.search)

            is PhotoIntent.SelectPhoto -> {
                _state.update {
                    it.copy(photoCurrent = intent.photo)
                }
            }
        }
    }

    fun onPhotoSaved(path: File) {

    }

    fun getOutputDirectory(context: Context): File {
        val mediaDir = context.externalMediaDirs.firstOrNull()?.let {
            File(it, "AlarmDemoPhotos").apply { mkdirs() }
        }
        return if (mediaDir != null && mediaDir.exists()) mediaDir else context.filesDir
    }

    private fun loadPhotos() = viewModelScope.launch {

        /*val photos = getPhotoListUseCase.invoke()

        _state.update {
            it.copy(photoList = photos)
        }*/
    }

    private fun search(date: String) = viewModelScope.launch {

        /*  val photos = getPhotoListUseCase.invoke()

          _state.update {
              it.copy(photoList = photos)
          }*/
    }
}