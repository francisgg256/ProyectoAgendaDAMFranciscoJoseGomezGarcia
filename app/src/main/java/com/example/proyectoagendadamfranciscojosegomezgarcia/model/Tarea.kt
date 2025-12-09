package com.example.proyectoagendadamfranciscojosegomezgarcia.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tareas")
data class Tarea(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String,
    val descripcion: String?,
    val prioridad: Int,      // se puede mapear a Spinner
    val urgencia: Int,       // se puede mapear a SeekBar (0-10)
    val completada: Boolean  // se puede mapear a CheckBox
)
