package com.alarm.demo.presentation.main.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alarm.demo.domain.repo.PhotoRepo
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.syntax.simple.intent
import org.orbitmvi.orbit.syntax.simple.reduce
import org.orbitmvi.orbit.viewmodel.container

class HistoryViewModel(
    private val photoRepo: PhotoRepo
) : ContainerHost<HistoryState, HistorySideEffect>, ViewModel() {

    override val container = container<HistoryState, HistorySideEffect>(HistoryState())

    init {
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

    fun deletePhoto(photoId: String) = intent {
        photoRepo.deletePhoto(photoId)

        loadPhotos()
    }

    private fun search(date: String) = viewModelScope.launch {

        /*  val photos = getPhotoListUseCase.invoke()

          _state.update {
              it.copy(photoList = photos)
          }*/
    }
}