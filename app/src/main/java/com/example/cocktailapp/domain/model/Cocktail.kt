package com.example.cocktailapp.domain.model

data class Cocktail(
    val id: String,
    val name: String,
    val category: String,
    val alcoholic: String,
    val glass: String,
    val instructions: String,
    val thumbnail: String,
    val ingredients: List<String>
)