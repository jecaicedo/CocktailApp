package com.example.cocktailapp.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cocktailapp.domain.model.Cocktail
import com.example.cocktailapp.domain.repository.CocktailRepository
import com.example.cocktailapp.presentation.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: CocktailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Cocktail>>(UiState.Loading)
    val uiState: StateFlow<UiState<Cocktail>> = _uiState.asStateFlow()

    fun loadCocktail(id: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.getCocktailById(id)
                .onSuccess  { _uiState.value = UiState.Success(it) }
                .onFailure  { _uiState.value = UiState.Error(it.message ?: "Error") }
        }
    }
}