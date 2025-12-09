package com.example.proyectoagendadamfranciscojosegomezgarcia.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.example.proyectoagendadamfranciscojosegomezgarcia.fragments.ConsumoApiFragment
import com.example.proyectoagendadamfranciscojosegomezgarcia.fragments.PerfilFragment
import com.example.proyectoagendadamfranciscojosegomezgarcia.fragments.PreferenciasFragment
import com.example.proyectoagendadamfranciscojosegomezgarcia.fragments.TareasFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private var nombreUsuario: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nombreUsuario = intent.getStringExtra("nombre_usuario")

        // Fragment por defecto (por ejemplo tareas)
        mostrarFragmentTareas()

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_perfil -> mostrarFragmentPerfil()
                R.id.menu_preferencias -> mostrarFragment(PreferenciasFragment())
                R.id.menu_api -> mostrarFragment(ConsumoApiFragment())
                R.id.menu_tareas -> mostrarFragmentTareas()
            }
            true
        }
    }

    private fun mostrarFragmentPerfil() {
        val fragment = PerfilFragment()
        val bundle = Bundle()
        bundle.putString("nombre_usuario", nombreUsuario)
        fragment.arguments = bundle
        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainerView, fragment).commit()
    }

    private fun mostrarFragmentTareas() {
        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainerView, TareasFragment()).commit()
    }

    private fun mostrarFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainerView, fragment).commit()
    }
}

