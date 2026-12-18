package com.example.listatareas

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listatareas.ui.theme.UT2_PY_Clase_MTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UT2_PY_Clase_MTheme {
                PantallaTareas()
            }
        }
    }
}

class Tarea(
    val id: Int,
    val titulo: String,
    hechaInicial: Boolean = false
) {
    var hecha by mutableStateOf(hechaInicial)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaTareas() {
    val tareas = remember {
        mutableStateListOf(
            Tarea(1, "Estudiar mucho compose"),
            Tarea(2, "Comprar el pan"),
            Tarea(3, "Otra cosa")
        )
    }

    var mostrarAnadir by remember { mutableStateOf(false) }
    var textoTarea by remember { mutableStateOf("") }
    var siguienteId by remember { mutableIntStateOf(4) }
    var menuAbierto by remember { mutableStateOf(false) }

    val contexto = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Lista de tareas") },
                actions = {
                    Box {
                        IconButton(onClick = { menuAbierto = true }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_more_vert),
                                contentDescription = "Más opciones"
                            )
                        }
                        DropdownMenu(
                            expanded = menuAbierto,
                            onDismissRequest = { menuAbierto = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Borrar completadas") },
                                onClick = {
                                    tareas.removeAll { it.hecha }
                                    menuAbierto = false
                                }
                            )

                            DropdownMenuItem(
                                text = { Text("Borrar todas") },
                                onClick = {
                                    tareas.removeAll { it.hecha || !it.hecha }
                                    menuAbierto = false
                                }
                            )
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { mostrarAnadir = true }
            ) {
                Icon(
                    painter = painterResource(R.drawable.add_2),
                    contentDescription = "Añadir tarea"
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tareas, key = { it.id }) { tarea ->
                FilaTarea(
                    tarea = tarea,
                    onEliminar = { tareas.remove(tarea) },
                    onCambiar = { marcada -> tarea.hecha = marcada }
                )
            }
        }

        if (mostrarAnadir) {
            AlertDialog(
                onDismissRequest = {
                    mostrarAnadir = false
                    textoTarea = ""
                },
                title = { Text("Nueva tarea") },
                text = {
                    OutlinedTextField(
                        value = textoTarea,
                        onValueChange = { textoTarea = it },
                        label = { Text("Descripción de la tarea") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            val tituloLimpio = textoTarea.trim()
                            if (tituloLimpio.isNotEmpty()) {
                                tareas.add(Tarea(siguienteId, tituloLimpio))
                                siguienteId++
                                mostrarAnadir = false
                                textoTarea = ""
                                Toast.makeText(
                                    contexto,
                                    "Tarea añadida correctamente",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    ) {
                        Text("Añadir")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            mostrarAnadir = false
                            textoTarea = ""
                        }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun FilaTarea(
    tarea: Tarea,
    onEliminar: () -> Unit,
    onCambiar: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = { onCambiar(!tarea.hecha) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = tarea.hecha,
                onCheckedChange = onCambiar
            )
            Text(
                text = tarea.titulo,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                textDecoration = if (tarea.hecha) TextDecoration.LineThrough else null
            )
            IconButton(onClick = onEliminar) {
                Icon(
                    painter = painterResource(R.drawable.ic_delete),
                    contentDescription = "Borrar tarea"
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TareasPreview() {
    UT2_PY_Clase_MTheme {
        PantallaTareas()
    }
}