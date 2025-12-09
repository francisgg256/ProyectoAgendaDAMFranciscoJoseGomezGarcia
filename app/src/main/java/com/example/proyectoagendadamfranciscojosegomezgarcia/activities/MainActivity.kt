package com.example.proyectoagendadamfranciscojosegomezgarcia.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Mostrar fragment por defecto (por ejemplo tareas)
        mostrarFragment(TareasFragment())

        // Configurar BottomNavigationView
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_perfil -> mostrarFragment(PerfilFragment())
                R.id.menu_preferencias -> mostrarFragment(PreferenciasFragment())
                R.id.menu_api -> mostrarFragment(ConsumoApiFragment())
                R.id.menu_tareas -> mostrarFragment(TareasFragment())
            }
            true
        }
    }

    private fun mostrarFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView, fragment)
            .commit()
    }
}
