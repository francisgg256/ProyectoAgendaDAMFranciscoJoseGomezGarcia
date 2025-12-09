package com.example.proyectoagendadamfranciscojosegomezgarcia.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.proyectoagendadamfranciscojosegomezgarcia.model.Usuario


@Dao
interface UsuarioDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertarUsuario(usuario: Usuario)

    @Query("SELECT * FROM usuarios WHERE nombreUsuario = :nombre AND password = :password LIMIT 1")
    suspend fun login(nombre: String, password: String): Usuario?

    @Query("SELECT * FROM usuarios WHERE nombreUsuario = :nombre LIMIT 1")
    suspend fun obtenerPorNombre(nombre: String): Usuario?

    @Update
    suspend fun actualizarUsuario(usuario: Usuario)
}

