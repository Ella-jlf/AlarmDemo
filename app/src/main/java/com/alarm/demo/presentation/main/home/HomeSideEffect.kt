package com.alarm.demo.presentation.main.home

import com.alarm.demo.presentation.main.Screen

sealed class HomeSideEffect {
    object DoNothing : HomeSideEffect()
}