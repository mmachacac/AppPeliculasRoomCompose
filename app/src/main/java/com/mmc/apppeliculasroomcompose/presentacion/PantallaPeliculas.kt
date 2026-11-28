package com.mmc.apppeliculasroomcompose.presentacion

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmc.apppeliculasroomcompose.data.Pelicula
import com.mmc.apppeliculasroomcompose.viewmodel.PeliculaViewModel

@Composable
fun PantallaPeliculas(
    viewModel: PeliculaViewModel,
    onEditar: (Int) -> Unit
) {
    val context = LocalContext.current

    var titulo by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }

    val peliculas by viewModel.listaPeliculas
        .collectAsStateWithLifecycle(initialValue = emptyList())

    var peliculaEliminar by remember {
        mutableStateOf<Pelicula?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Registro de películas",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = genero,
            onValueChange = { genero = it },
            label = { Text("Género") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = anio,
            onValueChange = { anio = it },
            label = { Text("Año de estreno") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = {
                val anioNumero = anio.toIntOrNull()

                when {
                    titulo.isBlank() ||
                            genero.isBlank() ||
                            anio.isBlank() -> {
                        Toast.makeText(
                            context,
                            "Complete todos los campos",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    anioNumero == null ||
                            anioNumero !in 1900..2100 -> {
                        Toast.makeText(
                            context,
                            "Ingrese un año entre 1900 y 2100",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    else -> {
                        viewModel.agregarPelicula(
                            titulo.trim(),
                            genero.trim(),
                            anioNumero
                        ) {
                            Toast.makeText(
                                context,
                                "Película registrada correctamente",
                                Toast.LENGTH_SHORT
                            ).show()

                            titulo = ""
                            genero = ""
                            anio = ""
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar Película")
        }

        HorizontalDivider()

        Text(
            text = "Películas registradas",
            style = MaterialTheme.typography.titleLarge
        )

        if (peliculas.isEmpty()) {
            Text("No hay películas registradas")
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(peliculas, key = { it.id }) { pelicula ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = pelicula.titulo,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text("Género: ${pelicula.genero}")
                            Text("Año: ${pelicula.anio}")
                            Text("ID: ${pelicula.id}")
                        }

                        IconButton(
                            onClick = { onEditar(pelicula.id) }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Editar"
                            )
                        }

                        IconButton(
                            onClick = {
                                peliculaEliminar = pelicula
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Eliminar",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }

    peliculaEliminar?.let { pelicula ->

        AlertDialog(
            onDismissRequest = {
                peliculaEliminar = null
            },
            title = {
                Text("Confirmar eliminación")
            },
            text = {
                Text("¿Desea eliminar ${pelicula.titulo}?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.eliminarPelicula(pelicula) {
                            peliculaEliminar = null

                            Toast.makeText(
                                context,
                                "Película eliminada correctamente",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                ) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        peliculaEliminar = null
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}
