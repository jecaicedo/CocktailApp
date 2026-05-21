package com.example.cocktailapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.cocktailapp.domain.model.Cocktail

@Entity(tableName = "cocktails")
data class CocktailEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val alcoholic: String,
    val glass: String,
    val instructions: String,
    val thumbnail: String,
    val ingredients: String
) {
    fun toDomain(): Cocktail = Cocktail(
        id           = id,
        name         = name,
        category     = category,
        alcoholic    = alcoholic,
        glass        = glass,
        instructions = instructions,
        thumbnail    = thumbnail,
        ingredients  = if (ingredients.isBlank()) emptyList()
        else ingredients.split(",").map { it.trim() }
    )
}

fun Cocktail.toEntity(): CocktailEntity = CocktailEntity(
    id           = id,
    name         = name,
    category     = category,
    alcoholic    = alcoholic,
    glass        = glass,
    instructions = instructions,
    thumbnail    = thumbnail,
    ingredients  = ingredients.joinToString(",")
)