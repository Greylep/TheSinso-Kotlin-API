package com.example.thesinso

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class PersonajeViewModel : ViewModel() {

    private val repository = PersonajeRepository()

    // Livedata para la lista de personajes
    private val _personajes = MutableLiveData<List<Personaje>>()
    val personajes: LiveData<List<Personaje>> = _personajes

    // Livedata para gestionar el estado de carga (Progress Bar)
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    // Livedata para gestionar mensajes de error
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init {
        // Cargar datos automáticamente al iniciar
        cargarPersonajes()
    }

    fun cargarPersonajes() {
        viewModelScope.launch {
            _isLoading.postValue(true)
            _error.postValue(null)

            val listaRaw = repository.obtenerPersonajes()

            if (listaRaw != null) {
                if (listaRaw.isEmpty()) {
                    _error.postValue("No se encontraron personajes [cite: 18]")
                } else {
                    // Forzamos que el valor no es nulo tras la comprobación anterior
                    _personajes.postValue(listaRaw!!)
                }
            } else {
                _error.postValue("Error de conexión con la API [cite: 18]")
            }
            _isLoading.postValue(false)
        }
    }
}
