package com.example.thesinso

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // La URL base indicada en la práctica
    private const val BASE_URL = "https://thesimpsonsapi.com/api/"

    val apiService: SimpsonsApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Parsing JSON con Gson
            .build()
            .create(SimpsonsApiService::class.java)
    }
}