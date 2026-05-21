package com.example.cocktailapp.domain.repository

import com.example.cocktailapp.domain.model.Cocktail

interface CocktailRepository {
    suspend fun getCocktails(letter: String = "a"): Result<List<Cocktail>>
    suspend fun getCocktailById(id: String): Result<Cocktail>
}