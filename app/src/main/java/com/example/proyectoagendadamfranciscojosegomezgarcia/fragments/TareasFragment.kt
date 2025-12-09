package com.example.proyectoagendadamfranciscojosegomezgarcia.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.SearchView
import android.widget.SeekBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.example.proyectoagendadamfranciscojosegomezgarcia.adapters.TareaAdapter
import com.example.proyectoagendadamfranciscojosegomezgarcia.db.AgendaApp
import com.example.proyectoagendadamfranciscojosegomezgarcia.db.TareaDao
import com.example.proyectoagendadamfranciscojosegomezgarcia.model.Tarea
import kotlinx.coroutines.launch

class TareasFragment : Fragment(R.layout.fragment_tareas) {

    private lateinit var tareaDao: TareaDao
    private lateinit var adapter: TareaAdapter

    private var tareaSeleccionada: Tarea? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val app = requireActivity().application as AgendaApp
        tareaDao = app.tareaDao

        val etTitulo = view.findViewById(R.id.etTareaTitulo) as EditText
        val etDescripcion = view.findViewById(R.id.etTareaDescripcion) as EditText
        val spPrioridad = view.findViewById(R.id.spPrioridad) as Spinner
        val seekUrgencia = view.findViewById(R.id.seekUrgenciaTarea) as SeekBar
        val tvUrgenciaValor = view.findViewById(R.id.tvUrgenciaValorTarea) as TextView
        val cbCompletada = view.findViewById(R.id.cbCompletada) as CheckBox
        val btnCrear = view.findViewById(R.id.btnCrearTarea) as Button
        val btnActualizar = view.findViewById(R.id.btnActualizarTarea) as Button
        val btnBorrar = view.findViewById(R.id.btnBorrarTarea) as Button
        val rvTareas = view.findViewById(R.id.rvTareas) as RecyclerView
        val searchView = view.findViewById(R.id.searchTareas) as SearchView
        val btnCompartir = view.findViewById(R.id.btnCompartirTarea) as Button

        val prioridades = listOf("1", "2", "3")
        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, prioridades)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spPrioridad.adapter = spinnerAdapter

        tvUrgenciaValor.text = "Urgencia: ${seekUrgencia.progress}"
        seekUrgencia.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                tvUrgenciaValor.text = "Urgencia: $progress"
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        adapter = TareaAdapter { tarea -> cargarEnFormulario(tarea, etTitulo, etDescripcion, spPrioridad, seekUrgencia, cbCompletada) }
        rvTareas.adapter = adapter
        rvTareas.layoutManager = LinearLayoutManager(requireContext())

        observarTareas()
        configurarBusqueda(searchView)

        btnCrear.setOnClickListener {
            val t = construirTareaDesdeFormulario(null, etTitulo, etDescripcion, spPrioridad, seekUrgencia, cbCompletada)
            if (t != null) {
                viewLifecycleOwner.lifecycleScope.launch {
                    tareaDao.insertarTarea(t)
                    limpiarFormulario(etTitulo, etDescripcion, spPrioridad, seekUrgencia, cbCompletada)
                }
            }
        }

        btnActualizar.setOnClickListener {
            val seleccionada = tareaSeleccionada ?: return@setOnClickListener
            val t = construirTareaDesdeFormulario(seleccionada.id, etTitulo, etDescripcion, spPrioridad, seekUrgencia, cbCompletada)
            if (t != null) {
                viewLifecycleOwner.lifecycleScope.launch {
                    tareaDao.actualizarTarea(t)
                    limpiarFormulario(etTitulo, etDescripcion, spPrioridad, seekUrgencia, cbCompletada)
                    tareaSeleccionada = null
                }
            }
        }

        btnBorrar.setOnClickListener {
            val seleccionada = tareaSeleccionada ?: return@setOnClickListener
            viewLifecycleOwner.lifecycleScope.launch {
                tareaDao.borrarTarea(seleccionada)
                limpiarFormulario(etTitulo, etDescripcion, spPrioridad, seekUrgencia, cbCompletada)
                tareaSeleccionada = null
            }
        }

        btnCompartir.setOnClickListener {
            val t = tareaSeleccionada
            if (t == null) {
                Toast.makeText(requireContext(), "Selecciona una tarea primero", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val texto = "Tarea: ${t.titulo}\nDescripción: ${t.descripcion ?: ""}\nUrgencia: ${t.urgencia}"
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, texto)
            }
            startActivity(Intent.createChooser(intent, "Compartir tarea"))
        }

    }

    private fun observarTareas() {
        viewLifecycleOwner.lifecycleScope.launch {
            tareaDao.obtenerTodas().collect { lista ->
                adapter.setTareas(lista)
            }
        }
    }

    private fun configurarBusqueda(searchView: SearchView) {
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                val texto = newText ?: ""
                viewLifecycleOwner.lifecycleScope.launch {
                    tareaDao.buscarPorTitulo(texto).collect { lista ->
                        adapter.setTareas(lista)
                    }
                }
                return true
            }
        })
    }

    private fun cargarEnFormulario(
        tarea: Tarea,
        etTitulo: EditText,
        etDescripcion: EditText,
        spPrioridad: Spinner,
        seekUrgencia: SeekBar,
        cbCompletada: CheckBox
    ) {
        tareaSeleccionada = tarea
        etTitulo.setText(tarea.titulo)
        etDescripcion.setText(tarea.descripcion ?: "")
        spPrioridad.setSelection(tarea.prioridad.coerceIn(0, spPrioridad.count - 1))
        seekUrgencia.progress = tarea.urgencia
        cbCompletada.isChecked = tarea.completada
    }

    private fun construirTareaDesdeFormulario(
        id: Int?,
        etTitulo: EditText,
        etDescripcion: EditText,
        spPrioridad: Spinner,
        seekUrgencia: SeekBar,
        cbCompletada: CheckBox
    ): Tarea? {
        val titulo = etTitulo.text.toString().trim()
        if (titulo.isEmpty()) {
            Toast.makeText(requireContext(), "El título es obligatorio", Toast.LENGTH_SHORT).show()
            return null
        }
        val desc = etDescripcion.text.toString().trim()
        val prioridad = spPrioridad.selectedItemPosition  // 0,1,2...
        val urgencia = seekUrgencia.progress
        val completada = cbCompletada.isChecked

        return Tarea(
            id = id ?: 0,
            titulo = titulo,
            descripcion = desc.ifEmpty { null },
            prioridad = prioridad,
            urgencia = urgencia,
            completada = completada
        )
    }

    private fun limpiarFormulario(
        etTitulo: EditText,
        etDescripcion: EditText,
        spPrioridad: Spinner,
        seekUrgencia: SeekBar,
        cbCompletada: CheckBox
    ) {
        etTitulo.text.clear()
        etDescripcion.text.clear()
        spPrioridad.setSelection(0)
        seekUrgencia.progress = 0
        cbCompletada.isChecked = false
    }
}
