package com.example.aprenderpalabras

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aprenderpalabras.ui.theme.AprenderPalabrasTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AprenderPalabrasTheme {
                PantallaPrincipal()
            }
        }
    }
}

@Composable
fun PantallaPrincipal() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Menú de navegación", modifier = Modifier.padding(16.dp), fontSize = 20.sp)
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Aprender palabras") },
                    selected = false,
                    onClick = {
                        navController.navigate("inicio")
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Cerrar Sesión") },
                    selected = false,
                    onClick = {
                        navController.navigate("login")
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Crear usuario") },
                    selected = false,
                    onClick = {
                        navController.navigate("register")
                        scope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        NavHost(navController = navController, startDestination = "login") {
            composable("login") {
                PantallaLogin(
                    onLoginClick = { navController.navigate("inicio") },
                    openDrawer = { scope.launch { drawerState.open() } }
                )
            }
            composable("inicio") {
                ContenidoInicio(openDrawer = { scope.launch { drawerState.open() } })
            }
            composable("register") {
                PantallaRegister(
                    onLoginClick = { navController.navigate("inicio") },
                    openDrawer = { scope.launch { drawerState.open() } }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLogin(onLoginClick: () -> Unit, openDrawer: () -> Unit) {
    var usuario by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Aprender Palabras") },
                navigationIcon = {
                    IconButton(onClick = { openDrawer() }) {
                        Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Iniciar sesión", fontSize = 25.sp)
            Spacer(modifier = Modifier.height(16.dp))
            TextField(value = usuario, onValueChange = { usuario = it }, label = { Text("Usuario") })
            Spacer(modifier = Modifier.height(16.dp))
            TextField(value = contraseña, onValueChange = { contraseña = it }, label = { Text("Contraseña") })
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { onLoginClick() }) {
                Text("Iniciar sesión")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContenidoInicio(openDrawer: () -> Unit) {
    val listaPalabras = listOf(
        Palabra("Efímero", "Aquello que dura por muy poco tiempo."),
        Palabra("Resiliencia", "Capacidad de adaptación de un ser vivo frente a un agente perturbador."),
        Palabra("Elocuencia", "Facultad de hablar con fluidez y propiedad para convencer."),
        Palabra("Serendipia", "Hallazgo afortunado e inesperado que se produce cuando se está buscando otra cosa."),
        Palabra("Ojalá", "Denota vivo deseo de que suceda algo."),
        Palabra("Inmarcesible", "Que no se puede marchitar."),
        Palabra("Etéreo", "Extremadamente delicado y ligero, algo fuera de este mundo."),
        Palabra("Sempiterno", "Que durará siempre; que habiendo tenido principio, no tendrá fin."),
        Palabra("Perenne", "Continuo, incesante, que no se interrumpe."),
        Palabra("Melifluo", "Sonido suave, dulce y delicado."),
        Palabra("Ataraxia", "Estado de ánimo gracias al cual una persona alcanza el equilibrio y la felicidad."),
        Palabra("Nefelibata", "Dicho de una persona: Que anda por las nubes, distraída."),
        Palabra("Alba", "Primera luz del día antes de salir el sol."),
        Palabra("Luminiscencia", "Propiedad de un cuerpo de emitir una luz débil pero visible en la oscuridad."),
        Palabra("Mondongo", "Intestinos y panza de las reses (curiosidad lingüística)."),
        Palabra("Bonhomía", "Afabilidad, sencillez, bondad y honradez en el carácter."),
        Palabra("Petricor", "El nombre que recibe el olor a lluvia en suelos secos."),
        Palabra("Infinito", "Que no tiene ni puede tener fin ni término."),
        Palabra("Soledad", "Estado de estar solo, voluntaria o involuntariamente."),
        Palabra("Aurora", "Luz sonrosada que precede inmediatamente a la salida del sol.")
    )
    var palabraActual by remember { mutableStateOf(palabraRandom(listaPalabras)) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Inicio") },
                navigationIcon = {
                    IconButton(onClick = { openDrawer() }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menú")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Palabra del día",
                fontSize = 25.sp
            )

            Spacer(modifier = Modifier.height(35.dp))


            Text(
                text = palabraActual.palabra,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(10.dp))


            Text(
                text = palabraActual.definicion,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(20.dp))


            Button(
                onClick = {
                    palabraActual = palabraRandom(listaPalabras)
                }
            ) {
                Text("Nueva palabra")
            }
        }
    }
}

fun palabraRandom(lista : List<Palabra>) : Palabra {
    return lista.random()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegister(onLoginClick: () -> Unit, openDrawer: () -> Unit) {
    var usuario by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Aprender Palabras") },
                navigationIcon = {
                    IconButton(onClick = { openDrawer() }) {
                        Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Registrarse",
                fontSize = 25.sp

            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = usuario,
                onValueChange = { usuario = it },
                label = { Text("Usuario") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(value = contraseña, onValueChange = { contraseña = it }, label = { Text("Contraseña") })
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { onLoginClick() }) {
                Text("Crear usuario")
            }
        }
    }
}