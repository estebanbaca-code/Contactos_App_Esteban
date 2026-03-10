package com.example.contactosapp



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

import com.example.contactos_app.ui.theme.BluePrimary
import com.example.contactos_app.ui.theme.BlueVeryLight
import com.example.contactos_app.ui.theme.BlueLight

// Colores


// Modelo
data class Contacto(
    val nombre: String,
    val telefono: String,
    val correo: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaContactos() {

    var busqueda by remember { mutableStateOf("") }

    val contactos = listOf(
        Contacto("Juan Pérez", "7711234567", "juan@email.com"),
        Contacto("María López", "7719876543", "maria@email.com"),
        Contacto("Carlos Ruiz", "7712223344", "carlos@email.com"),
        Contacto("Ana Torres", "7715556666", "ana@email.com")
    )

    val contactosFiltrados = contactos.filter {
        it.nombre.contains(busqueda, ignoreCase = true)
    }

    Scaffold(

        containerColor = BlueVeryLight,



        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* navegar a formulario */ },
                containerColor = BluePrimary
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Agregar contacto",
                    tint = Color.White
                )
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            // 🔎 Barra de búsqueda corregida
            OutlinedTextField(
                value = busqueda,
                onValueChange = { busqueda = it },

                modifier = Modifier.fillMaxWidth(),

                placeholder = {
                    Text(
                        "Buscar contacto",
                        color = Color.Gray
                    )
                },

                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint = BluePrimary
                    )
                },

                singleLine = true,

                shape = RoundedCornerShape(20.dp),

                colors = OutlinedTextFieldDefaults.colors(

                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,

                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray,

                    focusedBorderColor = BluePrimary,
                    unfocusedBorderColor = BlueLight,

                    cursorColor = BluePrimary
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Lista de contactos
            LazyColumn {

                items(contactosFiltrados) { contacto ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = contacto.nombre,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = contacto.telefono,
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Text(
                                text = contacto.correo,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }

                }

            }

        }

    }

}