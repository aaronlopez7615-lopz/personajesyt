package com.example.rickmortyretrofit.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.rickmortyretrofit.data.model.Character
import com.example.rickmortyretrofit.data.repository.CharacterRepository
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val repo = CharacterRepository()

    private val _characters = MutableLiveData<List<Character>>()
    val characters: LiveData<List<Character>> = _characters

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init {
        loadCharacters()
    }

    fun loadCharacters(page: Int = 1) {
        viewModelScope.launch {
            val res = repo.getCharacters(page)
            if (res.isSuccess) {
                _characters.value = res.getOrNull()
                _error.value = null
            } else {
                _error.value = res.exceptionOrNull()?.localizedMessage ?: "Unknown error"
            }
        }
    }
}
