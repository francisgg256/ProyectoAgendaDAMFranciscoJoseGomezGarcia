package com.example.proyectoagendadamfranciscojosegomezgarcia.fragments

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.SeekBar
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.proyectoagendadamfranciscojosegomezgarcia.R

class PreferenciasFragment : Fragment(R.layout.fragment_preferencias) {

    private lateinit var prefs: SharedPreferences

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        prefs = requireContext().getSharedPreferences("agenda_prefs", Context.MODE_PRIVATE)

        val swModoOscuro = view.findViewById(R.id.swModoOscuro) as Switch
        val seekUrgencia = view.findViewById(R.id.seekUrgencia) as SeekBar
        val tvUrgenciaValor = view.findViewById(R.id.tvUrgenciaValor) as TextView
        val btnGuardar = view.findViewById(R.id.btnGuardarPref) as Button

        val modoOscuro = prefs.getBoolean("modo_oscuro", false)
        val urgencia = prefs.getInt("urgencia_defecto", 0)

        swModoOscuro.isChecked = modoOscuro
        seekUrgencia.progress = urgencia
        tvUrgenciaValor.text = "Urgencia: $urgencia"

        seekUrgencia.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                tvUrgenciaValor.text = "Urgencia: $progress"
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        btnGuardar.setOnClickListener {
            val editor = prefs.edit()
            editor.putBoolean("modo_oscuro", swModoOscuro.isChecked)
            editor.putInt("urgencia_defecto", seekUrgencia.progress)
            editor.apply()

            Toast.makeText(requireContext(), "Preferencias guardadas", Toast.LENGTH_SHORT).show()
        }
    }
}
