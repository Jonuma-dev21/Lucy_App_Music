package fr.univlille.tac.lucy.data.api.model

import com.squareup.moshi.JsonClass

data class Photo(
    val id: String,
    val author: String,
    val download_url: String
)


