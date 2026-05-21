package com.example.cocktailapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CocktailDao {

    @Query("SELECT * FROM cocktails")
    suspend fun getAllCocktails(): List<CocktailEntity>

    @Query("SELECT * FROM cocktails WHERE id = :id")
    suspend fun getCocktailById(id: String): CocktailEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCocktails(cocktails: List<CocktailEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCocktail(cocktail: CocktailEntity)
}