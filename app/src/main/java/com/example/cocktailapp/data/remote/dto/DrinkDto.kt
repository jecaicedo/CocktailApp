package com.example.cocktailapp.data.remote.dto

import com.example.cocktailapp.domain.model.Cocktail
import com.google.gson.annotations.SerializedName

data class CocktailListResponse(
    @SerializedName("drinks") val drinks: List<DrinkDto>?
)

data class DrinkDto(
    @SerializedName("idDrink")         val idDrink: String?,
    @SerializedName("strDrink")        val strDrink: String?,
    @SerializedName("strCategory")     val strCategory: String?,
    @SerializedName("strAlcoholic")    val strAlcoholic: String?,
    @SerializedName("strGlass")        val strGlass: String?,
    @SerializedName("strInstructions") val strInstructions: String?,
    @SerializedName("strDrinkThumb")   val strDrinkThumb: String?,
    @SerializedName("strIngredient1")  val strIngredient1: String?,
    @SerializedName("strIngredient2")  val strIngredient2: String?,
    @SerializedName("strIngredient3")  val strIngredient3: String?,
    @SerializedName("strIngredient4")  val strIngredient4: String?,
    @SerializedName("strIngredient5")  val strIngredient5: String?,
    @SerializedName("strIngredient6")  val strIngredient6: String?,
    @SerializedName("strIngredient7")  val strIngredient7: String?,
    @SerializedName("strIngredient8")  val strIngredient8: String?,
    @SerializedName("strIngredient9")  val strIngredient9: String?,
    @SerializedName("strIngredient10") val strIngredient10: String?,
    @SerializedName("strIngredient11") val strIngredient11: String?,
    @SerializedName("strIngredient12") val strIngredient12: String?,
    @SerializedName("strIngredient13") val strIngredient13: String?,
    @SerializedName("strIngredient14") val strIngredient14: String?,
    @SerializedName("strIngredient15") val strIngredient15: String?
) {
    fun toCocktail(): Cocktail? {
        val id = idDrink ?: return null
        val ingredients = listOfNotNull(
            strIngredient1, strIngredient2, strIngredient3, strIngredient4,
            strIngredient5, strIngredient6, strIngredient7, strIngredient8,
            strIngredient9, strIngredient10, strIngredient11, strIngredient12,
            strIngredient13, strIngredient14, strIngredient15
        ).filter { it.isNotBlank() }

        return Cocktail(
            id           = id,
            name         = strDrink ?: "",
            category     = strCategory ?: "",
            alcoholic    = strAlcoholic ?: "",
            glass        = strGlass ?: "",
            instructions = strInstructions ?: "",
            thumbnail    = strDrinkThumb ?: "",
            ingredients  = ingredients
        )
    }
}