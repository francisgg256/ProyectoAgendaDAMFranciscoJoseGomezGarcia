package com.example.proyectoagendadamfranciscojosegomezgarcia.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class Usuario(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombreUsuario: String,
    val password: String,
    val nombreCompleto: String? = null,
    val email: String? = null
)
