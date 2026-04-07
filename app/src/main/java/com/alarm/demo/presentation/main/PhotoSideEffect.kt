package com.alarm.demo.presentation.main

sealed class PhotoSideEffect {
    object DoNothing : PhotoSideEffect()
}