package com.alarm.demo.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alarm.demo.domain.usecase.GetPhotoUseCase
import com.alarm.demo.domain.usecase.SavePhotoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PhotoViewModel(
    private val getPhotoListUseCase: GetPhotoUseCase,
    private val savePhotoUseCase: SavePhotoUseCase
) : ViewModel() {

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

    private fun loadPhotos() = viewModelScope.launch {

        val photos = getPhotoListUseCase.invoke()

        _state.update {
            it.copy(photoList = photos)
        }
    }

    private fun search(date: String) = viewModelScope.launch {

        val photos = getPhotoListUseCase.invoke()

        _state.update {
            it.copy(photoList = photos)
        }
    }
}