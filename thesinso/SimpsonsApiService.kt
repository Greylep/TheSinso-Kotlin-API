package com.example.thesinso

import retrofit2.Response
import retrofit2.http.GET

interface SimpsonsApiService {
    // El endpoint real según el PDF [cite: 9]
    // Si quieres la página 1 específicamente:
    @GET("characters?page=1")
    suspend fun obtenerPersonajes(): Response<PersonajeResponse>
}