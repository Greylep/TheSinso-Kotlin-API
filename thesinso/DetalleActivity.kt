package com.example.thesinso

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.thesinso.databinding.ActivityDetalleBinding
import com.squareup.picasso.Picasso

class DetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Recuperar el objeto Personaje (Requisito Parcelable)
        // Usamos la misma clave que en el Intent de MainActivity
        val personaje = intent.getParcelableExtra<Personaje>("PERSONAJE_EXTRA")

        personaje?.let { p ->
            // 2. Título dinámico con el nombre del personaje
            title = p.nombre

            // 3. Cargar imagen ampliada con Picasso
            Picasso.get()
                .load(p.imagenUrl)
                .into(binding.ivDetalle)

            // 4. Mostrar datos técnicos
            binding.tvFechaNac.text = "Fecha de nacimiento: ${p.fechaNacimiento ?: "No disponible"}"
            binding.tvGenero.text = "Género: ${p.genero}"
            binding.tvOcupacion.text = "Ocupación: ${p.ocupacion}"
            binding.tvEstado.text = "Estatus: ${p.estado}"

            // 5. Formatear y mostrar la lista de frases
            if (p.frases.isNotEmpty()) {
                val frasesFormateadas = p.frases.joinToString(separator = "\n\n") { "• $it" }
                binding.tvFrases.text = frasesFormateadas
            } else {
                binding.tvFrases.text = "Este personaje no tiene frases registradas."
            }
        }
    }
}