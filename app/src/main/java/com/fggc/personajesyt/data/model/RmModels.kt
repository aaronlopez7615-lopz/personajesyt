package com.example.rickmortyretrofit.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ApiResponse(
    val info: Info,
    val results: List<Character>
)

@JsonClass(generateAdapter = true)
data class Info(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

@JsonClass(generateAdapter = true)
data class Character(
    val id: Int,
    val name: String,
    val status: String?,
    val species: String?,
    val type: String?,
    val gender: String?,
    val origin: SimpleLocation?,
    val location: SimpleLocation?,
    val image: String,
    val episode: List<String>?
)

@JsonClass(generateAdapter = true)
data class SimpleLocation(
    val name: String,
    val url: String?
)
