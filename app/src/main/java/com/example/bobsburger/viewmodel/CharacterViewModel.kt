package com.example.bobsburger.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bobsburger.model.Character
import com.example.bobsburger.repository.CharacterRepository
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {

    private val repository = CharacterRepository()

    var characters = mutableStateListOf<Character>()
        private set

    init {
        fetchCharacters()
    }

    private fun fetchCharacters() {

        viewModelScope.launch {

            try {

                val response =
                    repository.getCharacters()

                // SOLO 80 personajes para mejor rendimiento
                characters.addAll(response)

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }
}