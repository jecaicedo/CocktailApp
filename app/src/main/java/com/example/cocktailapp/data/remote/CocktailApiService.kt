package com.example.cocktailapp.data.remote

import com.example.cocktailapp.data.remote.dto.CocktailListResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface CocktailApiService {

    @GET("search.php")
    suspend fun getCocktailsByFirstLetter(
        @Query("f") letter: String
    ): CocktailListResponse

    @GET("lookup.php")
    suspend fun getCocktailById(
        @Query("i") id: String
    ): CocktailListResponse
}