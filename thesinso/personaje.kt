package com.example.thesinso

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Personaje(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val nombre: String,
    @SerializedName("birthdate") val fechaNacimiento: String?,
    @SerializedName("gender") val genero: String,
    @SerializedName("occupation") val ocupacion: String,
    @SerializedName("portrait_path") val portraitPath: String,
    @SerializedName("phrases") val frases: List<String> = emptyList(),
    @SerializedName("status") val estado: String
) : Parcelable {
    // Propiedad calculada: construye la URL completa de la imagen
    val imagenUrl get() = "https://cdn.thesimpsonsapi.com/500$portraitPath"
}