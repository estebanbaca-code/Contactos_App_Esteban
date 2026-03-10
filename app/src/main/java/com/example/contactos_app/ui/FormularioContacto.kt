package com.example.contactos_app.ui

import android.content.Intent
import android.net.Uri
import android.util.Patterns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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


val Background = Color(0xFFF2F2F7)

@Composable
fun FormularioContacto(
    navController: NavController,
    database: AppDatabase,
    id: Int?
) {

    val context = LocalContext.current

    var nombre by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var foto by remember { mutableStateOf("") }

    var errorNombre by remember { mutableStateOf(false) }
    var errorTelefono by remember { mutableStateOf(false) }
    var errorCorreo by remember { mutableStateOf(false) }

    var imagenUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->

        uri?.let {

            try {
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (e: Exception) {}

            imagenUri = it
            foto = it.toString()
        }
    }


    LaunchedEffect(id) {

        if (id != null) {

            val contacto = database.contactoDao().obtenerContacto(id)

            nombre = contacto.nombre
            telefono = contacto.telefono
            correo = contacto.correo
            foto = contacto.foto

            if (foto.isNotEmpty())
                imagenUri = Uri.parse(foto)
        }
    }

    Scaffold(
        containerColor = Background
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            // HEADER AZUL
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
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

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {






                    Box(
                        modifier = Modifier
                            .size(140.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {

                        if (imagenUri != null) {

                            Image(
                                painter = rememberAsyncImagePainter(imagenUri),
                                contentDescription = "Foto",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                        } else {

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
                        nombre.ifBlank { "Nuevo Contacto" },
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                }

            }

            Spacer(modifier = Modifier.height(20.dp))


            Column(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
            ) {


                OutlinedTextField(
                    value = nombre,
                    onValueChange = {

                        if (it.length <= 15)
                            nombre = it

                        errorNombre = false
                    },
                    label = { Text("Nombre") },
                    leadingIcon = { Icon(Icons.Default.Person, null) },
                    isError = errorNombre,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                )

                if (errorNombre) {

                    Text(
                        "El nombre debe tener entre 3 y 15 caracteres",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )

                }

                Spacer(modifier = Modifier.height(12.dp))


                OutlinedTextField(
                    value = correo,
                    onValueChange = {

                        correo = it
                        errorCorreo = false
                    },
                    label = { Text("Correo") },
                    leadingIcon = { Icon(Icons.Default.Email, null) },
                    isError = errorCorreo,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                )

                if (errorCorreo) {

                    Text(
                        "Correo inválido",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )

                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = telefono,
                    onValueChange = {

                        if (it.length <= 12)
                            telefono = it.filter { c -> c.isDigit() }

                        errorTelefono = false
                    },
                    label = { Text("Móvil") },
                    leadingIcon = { Icon(Icons.Default.Phone, null) },
                    isError = errorTelefono,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                )

                if (errorTelefono) {

                    Text(
                        "Debe tener entre 9 y 12 números",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )

                }

                Spacer(modifier = Modifier.height(25.dp))

                Button(
                    onClick = { launcher.launch(arrayOf("image/*")) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.LightGray
                    )
                ) {

                    Text(
                        "Seleccionar foto",
                        color = Color.Black
                    )

                }

                Spacer(modifier = Modifier.height(20.dp))


                Button(
                    onClick = {

                        errorNombre = nombre.length < 3
                        errorTelefono = telefono.length < 9 || telefono.length > 12

                        errorCorreo =
                            correo.isNotBlank() &&
                                    !Patterns.EMAIL_ADDRESS.matcher(correo).matches()

                        if (!errorNombre && !errorTelefono && !errorCorreo) {

                            val contacto = Contacto(
                                id = id ?: 0,
                                nombre = nombre,
                                telefono = telefono,
                                correo = correo,
                                foto = foto
                            )

                            if (id == null)
                                database.contactoDao().insertar(contacto)
                            else
                                database.contactoDao().actualizar(contacto)

                            navController.popBackStack()
                        }

                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BluePrimary
                    ),
                    shape = RoundedCornerShape(25.dp)
                ) {

                    Text(
                        if (id == null) "Guardar" else "Actualizar",
                        color = Color.White,
                        fontSize = 18.sp
                    )

                }

            }

        }

    }

}