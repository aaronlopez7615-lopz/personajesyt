package com.example.rickmortyretrofit.data.repository

import com.example.rickmortyretrofit.data.api.RetrofitInstance
import com.example.rickmortyretrofit.data.model.Character

class CharacterRepository {
    private val api = RetrofitInstance.api

    suspend fun getCharacters(page: Int = 1): Result<List<Character>> {
        return try {
            val response = api.getCharacters(page)
            Result.success(response.results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
