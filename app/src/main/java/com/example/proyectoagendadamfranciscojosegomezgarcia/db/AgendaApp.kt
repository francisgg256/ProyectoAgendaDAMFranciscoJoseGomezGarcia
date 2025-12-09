package com.example.proyectoagendadamfranciscojosegomezgarcia.db

import android.app.Application

class AgendaApp : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
    val usuarioDao by lazy { database.usuarioDao() }
    val tareaDao by lazy { database.tareaDao() }
}
