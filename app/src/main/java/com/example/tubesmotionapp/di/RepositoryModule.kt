package com.example.tubesmotionapp.di

import com.example.tubesmotionapp.repository.TopAnimeRepository
import com.example.tubesmotionapp.repository.TopMangaRepository
import org.koin.dsl.module

val repositoryModule = module{
    single{ TopMangaRepository(get()) }
    single { TopAnimeRepository(get()) }
}