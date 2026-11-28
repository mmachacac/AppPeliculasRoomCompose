package com.mmc.apppeliculasroomcompose.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PeliculaDao {
    @Insert
    suspend fun insertar(pelicula: Pelicula)

    // Listar del registro más reciente al más antiguo
    @Query("SELECT * FROM peliculas ORDER BY id DESC")
    fun obtenerTodas(): Flow<List<Pelicula>>

    @Update
    suspend fun actualizar(pelicula: Pelicula)

    @Delete
    suspend fun eliminar(pelicula: Pelicula)

    // Buscar una película por su identificador
    @Query("SELECT * FROM peliculas WHERE id = :id")
    suspend fun obtenerPeliculaPorId(id: Int): Pelicula?

    // Buscar películas por año, ordenadas por título
    @Query("SELECT * FROM peliculas WHERE anio = :anio ORDER BY titulo")
    suspend fun buscarPorAnio(anio: Int): List<Pelicula>
}
