package com.example.contactos_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.*
import com.example.contactos_app.database.AppDatabase
import com.example.contactos_app.ui.ListaContactos
import com.example.contactos_app.ui.FormularioContacto
import com.example.contactos_app.ui.DetalleContacto

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(this)

        setContent {

            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "lista"
            ) {

                composable("lista") {
                    ListaContactos(navController, database)
                }


                composable("agregar") {
                    FormularioContacto(navController, database, null)
                }


                composable("editar/{id}") { backStackEntry ->

                    val id = backStackEntry.arguments
                        ?.getString("id")
                        ?.toInt()

                    FormularioContacto(navController, database, id)
                }


                composable("detalle/{id}") { backStackEntry ->

                    val id = backStackEntry.arguments
                        ?.getString("id")
                        ?.toInt() ?: 0

                    DetalleContacto(navController, database, id)
                }

            }

        }
    }
}