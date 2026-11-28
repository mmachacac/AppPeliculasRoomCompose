package com.mmc.apppeliculasroomcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mmc.apppeliculasroomcompose.presentacion.MenuPrincipal
import com.mmc.apppeliculasroomcompose.ui.theme.AppPeliculasRoomComposeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppPeliculasRoomComposeTheme {
                MenuPrincipal()
            }
        }
    }
}
