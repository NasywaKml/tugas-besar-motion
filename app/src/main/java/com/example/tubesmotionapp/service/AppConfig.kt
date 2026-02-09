package com.example.tubesmotionapp.service

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppConfig {
    fun getTopMangaService() : TopMangaService{
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.jikan.moe/v4/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        return retrofit.create(TopMangaService::class.java)
    }
    fun getTopAnimeService(): TopAnimeService{
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.jikan.moe/v4/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        return retrofit.create(TopAnimeService::class.java)
    }
}