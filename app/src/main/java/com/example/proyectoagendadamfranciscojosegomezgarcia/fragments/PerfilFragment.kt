package com.example.proyectoagendadamfranciscojosegomezgarcia.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.example.proyectoagendadamfranciscojosegomezgarcia.db.AgendaApp
import com.example.proyectoagendadamfranciscojosegomezgarcia.db.UsuarioDao
import kotlinx.coroutines.launch

class PerfilFragment : Fragment(R.layout.fragment_perfil) {

    private lateinit var usuarioDao: UsuarioDao
    private var nombreUsuario: String? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val app = requireActivity().application as AgendaApp
        usuarioDao = app.usuarioDao

        nombreUsuario = arguments?.getString("nombre_usuario")

        val tvUsuarioValor = view.findViewById(R.id.tvPerfilUsuarioValor) as TextView
        val etNombre = view.findViewById(R.id.etPerfilNombre) as EditText
        val etEmail = view.findViewById(R.id.etPerfilEmail) as EditText
        val btnGuardar = view.findViewById(R.id.btnPerfilGuardar) as Button

        viewLifecycleOwner.lifecycleScope.launch {
            nombreUsuario?.let { nombre ->
                val usuario = usuarioDao.obtenerPorNombre(nombre)
                usuario?.let {
                    tvUsuarioValor.text = it.nombreUsuario
                    etNombre.setText(it.nombreCompleto ?: "")
                    etEmail.setText(it.email ?: "")
                }
            }
        }

        btnGuardar.setOnClickListener {
            val nuevoNombreCompleto = etNombre.text.toString()
            val nuevoEmail = etEmail.text.toString()

            viewLifecycleOwner.lifecycleScope.launch {
                nombreUsuario?.let { nombre ->
                    val usuario = usuarioDao.obtenerPorNombre(nombre)
                    if (usuario != null) {
                        val actualizado = usuario.copy(nombreCompleto = nuevoNombreCompleto, email = nuevoEmail
                        )
                        usuarioDao.actualizarUsuario(actualizado)
                        requireActivity().runOnUiThread {
                            Toast.makeText(requireContext(), "Datos actualizados", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }
}

