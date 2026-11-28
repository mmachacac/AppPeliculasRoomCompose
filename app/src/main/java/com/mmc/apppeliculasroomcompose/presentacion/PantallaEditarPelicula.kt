package com.mmc.apppeliculasroomcompose.presentacion

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.mmc.apppeliculasroomcompose.viewmodel.PeliculaViewModel

@Composable
fun PantallaEditarPelicula(
    id: Int,
    viewModel: PeliculaViewModel,
    onVolver: () -> Unit
) {
    val context = LocalContext.current

    var titulo by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }
    var cargando by remember { mutableStateOf(true) }
    var encontrado by remember { mutableStateOf(false) }
    var guardando by remember { mutableStateOf(false) }

    // Recuperar los datos de la película
    LaunchedEffect(id) {
        val pelicula = viewModel.obtenerPelicula(id)

        if (pelicula != null) {
            titulo = pelicula.titulo
            genero = pelicula.genero
            anio = pelicula.anio.toString()
            encontrado = true
        }

        cargando = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Editar película",
            style = MaterialTheme.typography.headlineSmall
        )

        when {
            cargando -> {
                CircularProgressIndicator()
            }

            !encontrado -> {
                Text("Película no encontrada")

                Button(onClick = onVolver) {
                    Text("Volver")
                }
            }

            else -> {
                Text("ID: $id")

                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !guardando
                )

                OutlinedTextField(
                    value = genero,
                    onValueChange = { genero = it },
                    label = { Text("Género") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !guardando
                )

                OutlinedTextField(
                    value = anio,
                    onValueChange = { anio = it },
                    label = { Text("Año de estreno") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !guardando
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
                                guardando = true

                                viewModel.actualizarPelicula(
                                    id,
                                    titulo.trim(),
                                    genero.trim(),
                                    anioNumero
                                ) {
                                    Toast.makeText(
                                        context,
                                        "Película actualizada correctamente",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    onVolver()
                                }
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !guardando
                ) {
                    Text("Actualizar")
                }

                OutlinedButton(
                    onClick = onVolver,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !guardando
                ) {
                    Text("Cancelar")
                }
            }
        }
    }
}
