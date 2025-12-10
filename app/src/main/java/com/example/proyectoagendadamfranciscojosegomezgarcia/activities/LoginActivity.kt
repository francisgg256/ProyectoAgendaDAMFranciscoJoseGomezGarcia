package com.example.proyectoagendadamfranciscojosegomezgarcia.activities

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.example.proyectoagendadamfranciscojosegomezgarcia.db.AgendaApp
import com.example.proyectoagendadamfranciscojosegomezgarcia.db.UsuarioDao
import com.example.proyectoagendadamfranciscojosegomezgarcia.model.Usuario
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {

    private lateinit var usuarioDao: UsuarioDao
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val app = application as AgendaApp
        usuarioDao = app.usuarioDao

        prefs = getSharedPreferences("agenda_prefs", Context.MODE_PRIVATE)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val cbRecordar = findViewById<CheckBox>(R.id.cbRecordar)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        // Comprobar si ya hay sesión recordada
        val recordar = prefs.getBoolean("recordar_sesion", false)
        val usuarioGuardado = prefs.getString("usuario_guardado", null)
        if (recordar && usuarioGuardado != null) {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("nombre_usuario", usuarioGuardado)
            startActivity(intent)
            finish()
            return
        }

        btnRegister.setOnClickListener {
            val nombre = etUsername.text.toString()
            val pass = etPassword.text.toString()
            registrarUsuario(nombre, pass)
        }

        btnLogin.setOnClickListener {
            val nombre = etUsername.text.toString()
            val pass = etPassword.text.toString()
            hacerLogin(nombre, pass, cbRecordar)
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
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@LoginActivity, "Usuario registrado", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@LoginActivity, "Error al registrar", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun hacerLogin(nombre: String, pass: String, cbRecordar: CheckBox) {
        if (nombre.isBlank() || pass.isBlank()) {
            Toast.makeText(this, "Rellena usuario y contraseña", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            val usuario = usuarioDao.login(nombre, pass)
            withContext(Dispatchers.Main) {
                if (usuario != null) {

                    // Guardar preferencia de recordar sesión
                    if (cbRecordar.isChecked) {
                        prefs.edit()
                            .putBoolean("recordar_sesion", true)
                            .putString("usuario_guardado", usuario.nombreUsuario)
                            .apply()
                    } else {
                        prefs.edit()
                            .putBoolean("recordar_sesion", false)
                            .remove("usuario_guardado")
                            .apply()
                    }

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


