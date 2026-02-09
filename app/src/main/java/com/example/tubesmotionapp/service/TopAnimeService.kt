package com.example.tubesmotionapp.service

import com.example.tubesmotionapp.dto.TopAnimeResponse
import retrofit2.Response
import retrofit2.http.GET

interface TopAnimeService {
    @GET("top/anime")
    suspend fun getTopAnime() : Response<TopAnimeResponse>
}