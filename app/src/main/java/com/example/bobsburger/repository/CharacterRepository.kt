package com.example.bobsburger.repository

import com.example.bobsburger.network.RetrofitInstance

class CharacterRepository {

    suspend fun getCharacters() =
        RetrofitInstance.api.getCharacters()
}