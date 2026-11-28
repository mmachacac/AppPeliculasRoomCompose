package com.mmc.apppeliculasroomcompose.presentacion

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mmc.apppeliculasroomcompose.viewmodel.PeliculaViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    viewModel: PeliculaViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "inicio",
        modifier = modifier
    ) {
        composable("inicio") {
            PantallaPeliculas(
                viewModel = viewModel,
                onEditar = { id ->
                    navController.navigate("editar/$id")
                }
            )
        }

        composable("buscar") {
            PantallaBuscarPorAnio(
                viewModel = viewModel
            )
        }

        composable(
            route = "editar/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("id") ?: 0

            PantallaEditarPelicula(
                id = id,
                viewModel = viewModel,
                onVolver = {
                    navController.popBackStack()
                }
            )
        }
    }
}
