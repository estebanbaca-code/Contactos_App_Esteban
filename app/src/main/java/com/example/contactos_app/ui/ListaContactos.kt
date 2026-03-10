package com.example.contactos_app.ui

import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.contactos_app.database.AppDatabase
import com.example.contactos_app.data.Contacto

// 🎨 Colores
val BluePrimary = Color(0xFF465B90)
val BlueVeryLight = Color(0xFFF2F4FA)
val BlueLight = Color(0xFF9AA8D8)
val BlueDark = Color(0xFF2C3E66)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaContactos(navController: NavController, database: AppDatabase) {

    var contactos by remember { mutableStateOf(listOf<Contacto>()) }
    var busqueda by remember { mutableStateOf("") }

    // Cargar contactos
    fun cargarContactos() {
        contactos = database.contactoDao().obtenerContactos()
    }

    LaunchedEffect(Unit) {
        cargarContactos()
    }

    // Filtro búsqueda
    val contactosFiltrados = contactos.filter {
        it.nombre.contains(busqueda, ignoreCase = true)
    }

    Scaffold(

        containerColor = BlueVeryLight,

        floatingActionButton = {

            FloatingActionButton(
                onClick = { navController.navigate("agregar") },
                containerColor = BluePrimary
            ) {

                Icon(
                    Icons.Default.Add,
                    contentDescription = "Agregar",
                    tint = Color.White
                )

            }

        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            // 🔎 Barra de búsqueda mejorada
            OutlinedTextField(
                value = busqueda,
                onValueChange = { busqueda = it },

                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(6.dp, RoundedCornerShape(25.dp)),

                placeholder = { Text("Buscar contacto") },

                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint = BluePrimary
                    )
                },

                singleLine = true,

                shape = RoundedCornerShape(25.dp),

                colors = OutlinedTextFieldDefaults.colors(

                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,

                    focusedBorderColor = BluePrimary,
                    unfocusedBorderColor = BlueLight,

                    cursorColor = BluePrimary
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                itemsIndexed(contactosFiltrados) { index, contacto ->

                    val inicial = contacto.nombre.first().uppercase()

                    val mostrarSeparador =
                        index == 0 ||
                                contactosFiltrados[index - 1].nombre.first().uppercase() != inicial

                    if (mostrarSeparador) {

                        Text(
                            text = inicial,
                            modifier = Modifier.padding(vertical = 6.dp),
                            color = BluePrimary,
                            fontWeight = FontWeight.Bold
                        )

                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                navController.navigate("detalle/${contacto.id}")
                            }
                            .shadow(4.dp, RoundedCornerShape(16.dp))
                            .background(Color.White, RoundedCornerShape(16.dp))
                            .padding(16.dp),

                        verticalAlignment = Alignment.CenterVertically
                    ) {


                        if (contacto.foto.isNullOrEmpty()) {

                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .background(BlueLight, CircleShape),

                                contentAlignment = Alignment.Center
                            ) {

                                Text(
                                    text = inicial,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )

                            }

                        } else {

                            Image(
                                painter = rememberAsyncImagePainter(contacto.foto),
                                contentDescription = "Foto contacto",
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )

                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {

                            Text(
                                text = contacto.nombre,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = BlueDark
                            )

                            Spacer(modifier = Modifier.height(2.dp))

                            Text(
                                text = contacto.correo.ifBlank { contacto.telefono },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )

                        }

                    }

                }

            }

        }

    }

}