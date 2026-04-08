package com.alarm.demo.di

import com.alarm.demo.data.repo.PhotoRepoImpl
import com.alarm.demo.domain.repo.PhotoRepo
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun repoModule(): Module = module {
    single<PhotoRepo> { PhotoRepoImpl(get(), get()) }
}