package com.example.thesinso

import com.google.gson.annotations.SerializedName

data class PersonajeResponse(
    @SerializedName("results") val personajes: List<Personaje>
)