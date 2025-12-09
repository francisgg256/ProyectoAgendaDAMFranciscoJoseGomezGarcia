package com.example.proyectoagendadamfranciscojosegomezgarcia.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.example.proyectoagendadamfranciscojosegomezgarcia.model.Tarea

class TareaAdapter(private val onItemClick: (Tarea) -> Unit) : RecyclerView.Adapter<TareaViewHolder>() {

    private var tareas: List<Tarea> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TareaViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_tarea, parent, false)
        return TareaViewHolder(v)
    }

    override fun onBindViewHolder(holder: TareaViewHolder, position: Int) {
        val tarea = tareas[position]
        holder.bind(tarea, onItemClick)
    }

    override fun getItemCount(): Int = tareas.size

    fun setTareas(nuevaLista: List<Tarea>) {
        tareas = nuevaLista
        notifyDataSetChanged()
    }
}
