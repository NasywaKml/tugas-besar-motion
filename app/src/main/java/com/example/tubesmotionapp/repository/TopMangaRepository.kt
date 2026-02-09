package com.example.tubesmotionapp.repository

import com.example.tubesmotionapp.entity.TopManga
import com.example.tubesmotionapp.service.TopMangaService
import com.example.tubesmotionapp.mapper.toDomain

class TopMangaRepository(private val topMangaService : TopMangaService) {
    suspend fun getTopManga() : List<TopManga>{
        val response = topMangaService.getTopManga()
        if(!response.isSuccessful){
            throw Exception("failed to fetch data")
        }
        return response.body()?.data?.map{ topMangaDto ->
            topMangaDto.toDomain()
        }?: emptyList()
    }
    suspend fun getMangaById(id: Int): TopManga {
        val response = topMangaService.getMangaById(id)
        if (response.isSuccessful) {
            return response.body()?.data?.toDomain()
                ?: throw Exception("Data Manga Kosong")
        } else {
            throw Exception("Gagal ambil data: ${response.message()}")
        }
    }
}