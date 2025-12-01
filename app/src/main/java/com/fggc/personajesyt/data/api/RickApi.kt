package com.example.rickmortyretrofit.data.api

import com.example.rickmortyretrofit.data.model.ApiResponse
import retrofit3.http.GET
import retrofit3.http.Query

interface RickApi {
    // GET /character?page=1
    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int = 1): ApiResponse
}
