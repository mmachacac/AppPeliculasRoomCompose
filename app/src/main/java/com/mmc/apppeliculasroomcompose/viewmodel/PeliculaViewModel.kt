package com.mmc.apppeliculasroomcompose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmc.apppeliculasroomcompose.data.Pelicula
import com.mmc.apppeliculasroomcompose.data.PeliculaDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class PeliculaViewModel(private val dao: PeliculaDao) : ViewModel() {

    // Lista observable de películas
    val listaPeliculas: Flow<List<Pelicula>> = dao.obtenerTodas()

    // Registrar una película
    fun agregarPelicula(
        titulo: String,
        genero: String,
        anio: Int,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch {
            dao.insertar(
                Pelicula(titulo = titulo, genero = genero, anio = anio)
            )
            onSuccess()
        }
    }

    // Actualizar una película existente
    fun actualizarPelicula(
        id: Int,
        titulo: String,
        genero: String,
        anio: Int,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch {
            dao.actualizar(
                Pelicula(id = id, titulo = titulo, genero = genero, anio = anio)
            )
            onSuccess()
        }
    }

    // Eliminar una película
    fun eliminarPelicula(
        pelicula: Pelicula,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch {
            dao.eliminar(pelicula)
            onSuccess()
        }
    }

    // Obtener una película por ID
    suspend fun obtenerPelicula(id: Int): Pelicula? {
        return dao.obtenerPeliculaPorId(id)
    }

    // Buscar películas por año de estreno
    suspend fun buscarPorAnio(anio: Int): List<Pelicula> {
        return dao.buscarPorAnio(anio)
    }
}
