package com.mmc.apppeliculasroomcompose.presentacion

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mmc.apppeliculasroomcompose.data.PeliculaDatabase
import com.mmc.apppeliculasroomcompose.viewmodel.PeliculaViewModel
import com.mmc.apppeliculasroomcompose.viewmodel.PeliculaViewModelFactory
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuPrincipal() {

    val context = LocalContext.current

    val dao = remember {
        PeliculaDatabase.obtenerInstancia(context).peliculaDao()
    }

    val peliculaViewModel: PeliculaViewModel = viewModel(
        factory = PeliculaViewModelFactory(dao)
    )

    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = backStackEntry?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {

                Text(
                    text = "Mis Películas",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )

                HorizontalDivider()

                NavigationDrawerItem(
                    label = { Text("Películas (CRUD)") },
                    selected = rutaActual == "inicio" ||
                            rutaActual == "editar/{id}",
                    onClick = {
                        navController.navigate("inicio") {
                            popUpTo("inicio") {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }

                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(8.dp)
                )

                NavigationDrawerItem(
                    label = { Text("Buscar por año") },
                    selected = rutaActual == "buscar",
                    onClick = {
                        navController.navigate("buscar") {
                            popUpTo("inicio") {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }

                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Mis Películas") },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.open()
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Abrir menú"
                            )
                        }
                    }
                )
            }
        ) { innerPadding ->

            AppNavigation(
                navController = navController,
                viewModel = peliculaViewModel,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
