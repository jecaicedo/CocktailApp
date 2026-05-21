package com.example.cocktailapp.di

import android.content.Context
import androidx.room.Room
import com.example.cocktailapp.data.local.AppDatabase
import com.example.cocktailapp.data.local.CocktailDao
import com.example.cocktailapp.data.remote.CocktailApiService
import com.example.cocktailapp.data.repository.CocktailRepositoryImpl
import com.example.cocktailapp.domain.repository.CocktailRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides @Singleton
    fun provideOkHttpClient(): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()

    @Provides @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://www.thecocktaildb.com/api/json/v1/1/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides @Singleton
    fun provideCocktailApiService(retrofit: Retrofit): CocktailApiService =
        retrofit.create(CocktailApiService::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "cocktail_db").build()

    @Provides @Singleton
    fun provideCocktailDao(db: AppDatabase): CocktailDao = db.cocktailDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindCocktailRepository(impl: CocktailRepositoryImpl): CocktailRepository
}