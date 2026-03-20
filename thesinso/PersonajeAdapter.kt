package com.example.thesinso

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.thesinso.databinding.ItemPersonajeBinding
import com.squareup.picasso.Picasso

class PersonajeAdapter(
    private var personajes: List<Personaje>,
    private val onPersonajeClick: (Personaje) -> Unit // Para navegar al detalle
) : RecyclerView.Adapter<PersonajeAdapter.ViewHolder>() {

    // Usamos el Binding generado de 'item_personaje.xml' [cite: 29]
    inner class ViewHolder(val binding: ItemPersonajeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPersonajeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val personaje = personajes[position]

        with(holder.binding) {
            tvNombre.text = personaje.nombre

            // PICASSO: Carga de imagen remota (Requisito punto 161)
            Picasso.get()
                .load(personaje.imagenUrl)
                .placeholder(android.R.drawable.progress_indeterminate_horizontal) // Mientras carga
                .error(android.R.drawable.stat_notify_error) // Si falla
                .into(ivPersonaje)

            // Click para ir al detalle [cite: 31]
            root.setOnClickListener { onPersonajeClick(personaje) }
        }
    }

    override fun getItemCount(): Int = personajes.size

    // Método para actualizar la lista de forma eficiente [cite: 31]
    fun updateData(nuevaLista: List<Personaje>) {
        this.personajes = nuevaLista
        notifyDataSetChanged()
    }
}