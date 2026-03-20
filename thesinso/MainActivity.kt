package com.example.thesinso

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.thesinso.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: PersonajeViewModel by viewModels()
    private lateinit var adapter: PersonajeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Configurar el título dinámico
        title = "The Simpsons"

        configurarRecyclerView()
        observarViewModel()
    }

    private fun configurarRecyclerView() {
        // Inicializamos el adapter con una lista vacía y la lógica de clic
        adapter = PersonajeAdapter(emptyList()) { personaje ->
            // Al pulsar,
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra("PERSONAJE_EXTRA", personaje)
            }
            startActivity(intent)
        }

        binding.rvPersonajes.layoutManager = LinearLayoutManager(this)
        binding.rvPersonajes.adapter = adapter
    }

    private fun observarViewModel() {
        // Observamos la lista de personajes [cite: 28]
        viewModel.personajes.observe(this) { lista ->
            adapter.updateData(lista)
        }

        // Observamos el estado de carga para mostrar/ocultar el ProgressBar [cite: 18]
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        // Observamos errores (conexión, lista vacía, etc.) [cite: 18]
        viewModel.error.observe(this) { mensaje ->
            mensaje?.let {
                binding.tvError.text = it
                binding.tvError.visibility = View.VISIBLE
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            } ?: run {
                binding.tvError.visibility = View.GONE
            }
        }
    }
}