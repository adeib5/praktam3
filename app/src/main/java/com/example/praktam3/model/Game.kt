package com.example.praktam3.model

import com.google.gson.annotations.SerializedName

data class Game(
    @SerializedName("nama")
    val nama: String,

    @SerializedName("deskripsi")
    val deskripsi: String,

    @SerializedName("tahun")
    val tahun: String,

    @SerializedName("image_url")
    val imageUrl: String
)
