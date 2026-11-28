package com.mmc.apppeliculasroomcompose.presentacion

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.mmc.apppeliculasroomcompose.data.Pelicula
import com.mmc.apppeliculasroomcompose.viewmodel.PeliculaViewModel
import kotlinx.coroutines.launch

@Composable
fun PantallaBuscarPorAnio(
    viewModel: PeliculaViewModel
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var anio by remember { mutableStateOf("") }

    var resultados by remember {
        mutableStateOf<List<Pelicula>>(emptyList())
    }

    var busquedaRealizada by remember {
        mutableStateOf(false)
    }

    var buscando by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Buscar por año",
            style = MaterialTheme.typography.headlineSmall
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
            enabled = !buscando
        )

        Button(
            onClick = {
                val anioNumero = anio.toIntOrNull()

                if (anioNumero == null ||
                    anioNumero !in 1900..2100
                ) {
                    Toast.makeText(
                        context,
                        "Ingrese un año entre 1900 y 2100",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    buscando = true

                    scope.launch {
                        try {
                            resultados =
                                viewModel.buscarPorAnio(anioNumero)

                            busquedaRealizada = true
                        } finally {
                            buscando = false
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !buscando
        ) {
            Text("Buscar")
        }

        HorizontalDivider()

        if (buscando) {
            CircularProgressIndicator()
        } else if (busquedaRealizada) {

            Text(
                text = "Películas encontradas: ${resultados.size}",
                style = MaterialTheme.typography.titleMedium
            )

            if (resultados.isEmpty()) {
                Text("No se encontraron películas para el año ingresado")
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(resultados, key = { it.id }) { pelicula ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text(
                                text = pelicula.titulo,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text("Género: ${pelicula.genero}")
                            Text("Año: ${pelicula.anio}")
                            Text("ID: ${pelicula.id}")
                        }
                    }
                }
            }
        }
    }
}
