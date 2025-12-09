package com.example.proyectoagendadamfranciscojosegomezgarcia.adapters

import android.view.View
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.example.proyectoagendadamfranciscojosegomezgarcia.model.Tarea

class TareaViewHolder(v: View) : RecyclerView.ViewHolder(v) {
    private val tvTitulo = v.findViewById(R.id.tvItemTitulo) as TextView
    private val tvDescripcion = v.findViewById(R.id.tvItemDescripcion) as TextView
    private val tvInfo = v.findViewById(R.id.tvItemInfo) as TextView
    private val cbCompletada = v.findViewById(R.id.cbItemCompletada) as CheckBox

    fun bind(tarea: Tarea, onClick: (Tarea) -> Unit) {
        tvTitulo.text = tarea.titulo
        tvDescripcion.text = tarea.descripcion ?: ""
        tvInfo.text = "P: ${tarea.prioridad}  U: ${tarea.urgencia}"
        cbCompletada.isChecked = tarea.completada

        itemView.setOnClickListener {
            onClick(tarea)
        }
    }
}

