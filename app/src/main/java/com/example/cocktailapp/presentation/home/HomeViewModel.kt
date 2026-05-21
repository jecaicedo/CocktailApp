package com.example.cocktailapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cocktailapp.domain.model.Cocktail
import com.example.cocktailapp.domain.repository.CocktailRepository
import com.example.cocktailapp.notifications.NotificationHelper
import com.example.cocktailapp.presentation.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository         : CocktailRepository,
    private val notificationHelper : NotificationHelper
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Cocktail>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Cocktail>>> = _uiState.asStateFlow()

    init { loadCocktails() }

    fun loadCocktails() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.getCocktails("a")
                .onSuccess { list ->
                    _uiState.value = UiState.Success(list)
                    notificationHelper.showDataLoadedNotification(list.size)
                }
                .onFailure { err ->
                    _uiState.value = UiState.Error(err.message ?: "Error desconocido")
                }
        }
    }
}