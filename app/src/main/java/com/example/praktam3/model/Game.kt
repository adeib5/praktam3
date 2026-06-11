package com.example.praktam3.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Game(
    @SerializedName("nama")
    val nama: String? = null,

    @SerializedName("deskripsi")
    val deskripsi: String? = null,

    @SerializedName("tahun")
    val tahun: String? = null,

    @SerializedName("image_url")
    val imageUrl: String? = null,

    @SerializedName("developer")
    val developer: String? = null,

    @SerializedName("genre")
    val genre: String? = null,

) : Serializable
