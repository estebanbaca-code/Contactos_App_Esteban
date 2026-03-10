package com.example.contactos_app.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.contactos_app.data.Contacto
import com.example.contactos_app.database.AppDatabase

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleContacto(
    navController: NavController,
    database: AppDatabase,
    id: Int
) {

    val context = LocalContext.current

    var contacto by remember { mutableStateOf<Contacto?>(null) }

    var mostrarModal by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        contacto = database.contactoDao().obtenerContacto(id)
    }

    contacto?.let { c ->

        Scaffold(
            containerColor = Color(0xFFF2F2F2)
        ) { padding ->

            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(360.dp)
                ) {


                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(320.dp)
                            .background(BluePrimary)
                    ) {


                        IconButton(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(12.dp)
                        ) {

                            Icon(
                                Icons.Default.ArrowBack,
                                contentDescription = "Volver",
                                tint = Color.White
                            )

                        }


                        IconButton(
                            onClick = {
                                navController.navigate("editar/${c.id}")
                            },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(end = 60.dp, top = 12.dp)
                        ) {

                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "Editar",
                                tint = Color.White
                            )

                        }


                        IconButton(
                            onClick = {
                                mostrarModal = true
                            },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(12.dp)
                        ) {

                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Eliminar",
                                tint = Color.White
                            )

                        }


                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            if (c.foto.isNotEmpty()) {

                                Image(
                                    painter = rememberAsyncImagePainter(c.foto),
                                    contentDescription = "Foto",
                                    modifier = Modifier
                                        .size(140.dp)
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )

                            } else {

                                Box(
                                    modifier = Modifier
                                        .size(140.dp)
                                        .background(Color.White, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {

                                    Icon(
                                        Icons.Default.Person,
                                        contentDescription = "Foto",
                                        tint = BluePrimary,
                                        modifier = Modifier.size(70.dp)
                                    )

                                }

                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                c.nombre,
                                color = Color.White,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold
                            )

                        }

                    }


                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .offset(y = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(50.dp)
                    ) {

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {

                            IconButton(
                                onClick = {

                                    val intent = Intent(
                                        Intent.ACTION_DIAL,
                                        Uri.parse("tel:${c.telefono}")
                                    )

                                    context.startActivity(intent)

                                },
                                modifier = Modifier
                                    .size(72.dp)
                                    .background(Color.White, CircleShape)
                            ) {

                                Icon(
                                    Icons.Default.Phone,
                                    contentDescription = "Llamar",
                                    modifier = Modifier.size(32.dp)
                                )

                            }

                            Text("Llamar", fontSize = 14.sp)

                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {

                            IconButton(
                                onClick = {

                                    val intent = Intent(
                                        Intent.ACTION_SENDTO,
                                        Uri.parse("mailto:${c.correo}")
                                    )

                                    context.startActivity(intent)

                                },
                                modifier = Modifier
                                    .size(72.dp)
                                    .background(Color.White, CircleShape)
                            ) {

                                Icon(
                                    Icons.Default.Email,
                                    contentDescription = "Correo",
                                    modifier = Modifier.size(32.dp)
                                )

                            }

                            Text("Correo", fontSize = 14.sp)

                        }

                    }

                }

                Spacer(modifier = Modifier.height(40.dp))


                Card(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(28.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                Icons.Default.Email,
                                contentDescription = "Correo"
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {

                                Text(
                                    "Correo Electrónico",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )

                                Text(
                                    c.correo,
                                    fontSize = 18.sp
                                )

                            }

                        }

                        Spacer(modifier = Modifier.height(30.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                Icons.Default.Phone,
                                contentDescription = "Telefono"
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {

                                Text(
                                    "Teléfono",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )

                                Text(
                                    c.telefono,
                                    fontSize = 18.sp
                                )

                            }

                        }

                    }

                }

            }

        }


        if (mostrarModal) {

            ModalBottomSheet(
                onDismissRequest = { mostrarModal = false }
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        "Eliminar contacto",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text("¿Seguro que deseas eliminar este contacto?")

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {

                            database.contactoDao().eliminar(c)

                            mostrarModal = false

                            navController.navigate("lista") {
                                popUpTo("lista") { inclusive = true }
                            }

                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red
                        )
                    ) {

                        Text("Eliminar")

                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    TextButton(
                        onClick = { mostrarModal = false }
                    ) {

                        Text("Cancelar")

                    }

                }

            }

        }

    }
}