package com.example.tubesmotionapp.dto

import com.google.gson.annotations.SerializedName

data class TopAnimeResponse(
    @SerializedName("data") val data :List<TopAnimeDto>
)
