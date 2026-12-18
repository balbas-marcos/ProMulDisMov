package com.example.seccion_2_6_navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.seccion_2_6_navegacion.ui.theme.UT2_PY_Clase_MTheme
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavegacion()
        }
    }
} // Fin de MainActivity

@Serializable
data object Inicio : NavKey

@Serializable
data class Mensaje(val texto: String) : NavKey

@Serializable
data object Acerca : NavKey

@Composable
fun AppNavegacion() {
    val pilaPantallas = rememberNavBackStack(Inicio)

    fun volver() {
        pilaPantallas.removeLastOrNull()
    }

    UT2_PY_Clase_MTheme {
        NavDisplay(
            backStack = pilaPantallas,
            onBack = { volver() },
            entryProvider = entryProvider {
                entry<Inicio> {
                    PantallaInicio(
                        onVerTexto = { texto ->
                            pilaPantallas.add(Mensaje(texto))
                        }
                    )
                }

                entry<Mensaje> { elementoPila ->
                    PantallaMensaje(
                        texto = elementoPila.texto,
                        onVolver = { volver() },
                        onAcerca = { pilaPantallas.add(Acerca) }
                    )
                }

                entry<Acerca> {
                    PantallaAcerca(
                        onVolver = { volver() }
                    )
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicio(onVerTexto: (String) -> Unit) {
    var texto by rememberSaveable { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Navegación de Marcos Balbás") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Escribe un mensaje") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = { onVerTexto(texto) }) {
                Text("Ver mi texto")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaInicioPreview() {
    UT2_PY_Clase_MTheme {
        PantallaInicio(
            onVerTexto = {}
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaMensaje(
    texto: String,
    onVolver: () -> Unit,
    onAcerca: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tu mensaje") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            painter = painterResource(R.drawable.ic_atras),
                            contentDescription = "Atrás"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Has escrito: $texto")
            Button(onClick = onAcerca) {
                Text("Acerca de")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaMensajePreview() {
    UT2_PY_Clase_MTheme {
        PantallaMensaje(
            texto = "hola",
            onVolver = {},
            onAcerca = {}
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAcerca(
    onVolver: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Acerca de Marcos") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            painter = painterResource(R.drawable.ic_atras),
                            contentDescription = "Atrás"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Aplicación de navegación creada con Jetpack Navigation 3")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaAcercaPreview() {
    UT2_PY_Clase_MTheme {
        PantallaAcerca()
    }
}
