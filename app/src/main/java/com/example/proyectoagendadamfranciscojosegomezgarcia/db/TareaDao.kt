package com.example.proyectoagendadamfranciscojosegomezgarcia.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.proyectoagendadamfranciscojosegomezgarcia.model.Tarea
import kotlinx.coroutines.flow.Flow

@Dao
interface TareaDao {

    @Insert
    suspend fun insertarTarea(tarea: Tarea)

    @Update
    suspend fun actualizarTarea(tarea: Tarea)

    @Delete
    suspend fun borrarTarea(tarea: Tarea)

    @Query("SELECT * FROM tareas ORDER BY titulo ASC")
    fun obtenerTodas(): Flow<List<Tarea>>

    @Query("SELECT * FROM tareas WHERE titulo LIKE '%' || :texto || '%' ORDER BY titulo ASC")
    fun buscarPorTitulo(texto: String): Flow<List<Tarea>>
}
