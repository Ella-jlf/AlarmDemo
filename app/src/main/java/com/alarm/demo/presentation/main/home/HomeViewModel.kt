package com.alarm.demo.presentation.main.home

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alarm.demo.domain.entity.Photo
import com.alarm.demo.domain.repo.PhotoRepo
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.syntax.simple.intent
import org.orbitmvi.orbit.syntax.simple.reduce
import org.orbitmvi.orbit.viewmodel.container

class HomeViewModel(
    private val photoRepo: PhotoRepo
) : ContainerHost<HomeState, HomeSideEffect>, ViewModel() {

    override val container = container<HomeState, HomeSideEffect>(HomeState())

    init {
        loadPhotos()
    }

    fun onPhotoSaved(uri: Uri) = intent {

        val photo = photoRepo.readPhotoMeta(uri)

        photoRepo.savePhoto(photo)
        loadPhotos()
    }

    private fun loadPhotos() = intent {

        val photoList = photoRepo.getPhotoList()
        reduce {
            state.copy(
                photoList = photoList
            )
        }
    }

    private fun search(date: String) = viewModelScope.launch {

        /*  val photos = getPhotoListUseCase.invoke()

          _state.update {
              it.copy(photoList = photos)
          }*/
    }
}