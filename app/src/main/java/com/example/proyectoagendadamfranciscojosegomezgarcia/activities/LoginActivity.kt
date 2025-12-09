package com.example.proyectoagendadamfranciscojosegomezgarcia.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.example.proyectoagendadamfranciscojosegomezgarcia.db.AgendaApp
import com.example.proyectoagendadamfranciscojosegomezgarcia.db.UsuarioDao
import com.example.proyectoagendadamfranciscojosegomezgarcia.model.Usuario
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var usuarioDao: UsuarioDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val app = application as AgendaApp
        usuarioDao = app.usuarioDao

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val nombre = etUsername.text.toString()
            val pass = etPassword.text.toString()
            registrarUsuario(nombre, pass)
        }

        btnLogin.setOnClickListener {
            val nombre = etUsername.text.toString()
            val pass = etPassword.text.toString()
            hacerLogin(nombre, pass)
        }
    }

    private fun registrarUsuario(nombre: String, pass: String) {
        if (nombre.isBlank() || pass.isBlank()) {
            Toast.makeText(this, "Rellena usuario y contraseña", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            try {
                val nuevo = Usuario(
                    nombreUsuario = nombre,
                    password = pass
                )
                usuarioDao.insertarUsuario(nuevo)
                runOnUiThread {
                    Toast.makeText(this@LoginActivity, "Usuario registrado", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(this@LoginActivity, "Error al registrar", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun hacerLogin(nombre: String, pass: String) {
        if (nombre.isBlank() || pass.isBlank()) {
            Toast.makeText(this, "Rellena usuario y contraseña", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            val usuario = usuarioDao.login(nombre, pass)
            runOnUiThread {
                if (usuario != null) {
                    // Login correcto: ir a MainActivity y pasar nombre usuario por Intent.putExtra
                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    intent.putExtra("nombre_usuario", usuario.nombreUsuario)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this@LoginActivity, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

