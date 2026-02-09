package com.example.tubesmotionapp.repository

import com.example.tubesmotionapp.entity.TopAnime
import com.example.tubesmotionapp.mapper.toDomain
import com.example.tubesmotionapp.service.TopAnimeService

class TopAnimeRepository (private val animeService: TopAnimeService) {
    suspend fun getTopAnime() : List<TopAnime> {
        val response = animeService.getTopAnime()
        if (!response.isSuccessful) {
            throw Exception("Failed to fetch data")
        }
        return response.body()?.data?.map { animeDto ->
            animeDto.toDomain()

        } ?: emptyList()
    }
}