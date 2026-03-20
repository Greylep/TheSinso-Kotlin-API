package com.example.thesinso

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class PersonajeRepository {

    private val api = RetrofitClient.apiService

    /**
     * Obtiene la lista de personajes desde la API.
     * La rúbrica exige el uso de Coroutines con Dispatchers.IO.
     */
    suspend fun obtenerPersonajes(): List<Personaje>? {
        return withContext(Dispatchers.IO) {
            try {
                val respuesta = api.obtenerPersonajes()
                if (respuesta.isSuccessful) {
                    // Sacamos la lista 'personajes' de dentro del cuerpo del mensaje
                    respuesta.body()?.personajes
                } else {
                    android.util.Log.e("API_ERROR", "Error: ${respuesta.code()}")
                    null
                }
            } catch (e: Exception) {
                android.util.Log.e("API_ERROR", "Excepción: ${e.message}")
                null
            }
        }
    }
}