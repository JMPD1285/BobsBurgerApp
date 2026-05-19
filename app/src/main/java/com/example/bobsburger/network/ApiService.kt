package com.example.bobsburger.network

import com.example.bobsburger.model.Character
import retrofit2.http.GET

interface ApiService {

    @GET("characters/")
    suspend fun getCharacters(): List<Character>
}