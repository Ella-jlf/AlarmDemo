package com.alarm.demo.di

import com.alarm.demo.presentation.main.history.HistoryViewModel
import com.alarm.demo.presentation.main.home.HomeViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun viewModelModule(): Module = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::HistoryViewModel)
}