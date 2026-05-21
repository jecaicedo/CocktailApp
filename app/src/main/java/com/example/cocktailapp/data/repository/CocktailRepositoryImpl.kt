package com.example.cocktailapp.data.repository

import com.example.cocktailapp.data.local.CocktailDao
import com.example.cocktailapp.data.local.toEntity
import com.example.cocktailapp.data.remote.CocktailApiService
import com.example.cocktailapp.domain.model.Cocktail
import com.example.cocktailapp.domain.repository.CocktailRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class CocktailRepositoryImpl @Inject constructor(
    private val api: CocktailApiService,
    private val dao: CocktailDao
) : CocktailRepository {

    override suspend fun getCocktails(letter: String): Result<List<Cocktail>> =
        withContext(Dispatchers.IO) {
            try {
                val response  = api.getCocktailsByFirstLetter(letter)
                val cocktails = response.drinks?.mapNotNull { it.toCocktail() } ?: emptyList()
                if (cocktails.isNotEmpty()) {
                    dao.insertCocktails(cocktails.map { it.toEntity() })
                }
                Result.success(cocktails)
            } catch (e: Exception) {
                val cached = dao.getAllCocktails()
                if (cached.isNotEmpty()) Result.success(cached.map { it.toDomain() })
                else Result.failure(e)
            }
        }

    override suspend fun getCocktailById(id: String): Result<Cocktail> =
        withContext(Dispatchers.IO) {
            try {
                val response = api.getCocktailById(id)
                val cocktail = response.drinks?.firstOrNull()?.toCocktail()
                    ?: return@withContext Result.failure(Exception("Cóctel no encontrado"))
                dao.insertCocktail(cocktail.toEntity())
                Result.success(cocktail)
            } catch (e: Exception) {
                val cached = dao.getCocktailById(id)
                if (cached != null) Result.success(cached.toDomain())
                else Result.failure(e)
            }
        }
}