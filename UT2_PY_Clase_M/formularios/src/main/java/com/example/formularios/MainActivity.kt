package com.example.formularios

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.formularios.ui.theme.UT2_PY_Clase_MTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d("Contador", "onCreate")
        setContent {
            PantallaRegistro()
        }
    }
}




@Preview(showBackground = true, showSystemUi = true)
@Composable
fun pantallaRegistro(){
    PantallaRegistro()
}
@Composable
private fun PantallaRegistro() {
    UT2_PY_Clase_MTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            FormularioRegistro(modifier = Modifier.padding(innerPadding))
        }
    }
}

@Composable
fun FormularioRegistro(modifier: Modifier = Modifier){
    var mensaje by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var passwd by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var acepta by remember { mutableStateOf(false) }
    val opciones = listOf("Presencial", "On-line", "Mixta")
    var modalidad by remember { mutableStateOf(mutableStateOf(opciones[0])) }


    Column(
        modifier = modifier
            .padding(16.dp)
            .imePadding()
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(30.dp),
    ) { 

        Text(mensaje)
        OutlinedTextField(
            value = nombre,
            onValueChange = {nombre = it},
            label = {Text("Nombre")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()

        )
        OutlinedTextField(
            value = apellidos,
            onValueChange = {apellidos = it},
            label = {Text("Apellidos")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()

        )
        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            label = {Text("Email")},
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()

        )
        OutlinedTextField(
            value = passwd,
            onValueChange = {passwd = it},
            label = {Text("Password")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()

        )
        OutlinedTextField(
            value = edad,
            onValueChange = {edad = it},
            label = {Text("Edad")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()

        )
        OutlinedTextField(
            value = telefono,
            onValueChange = {passwd = telefono},
            label = {Text("Telefono")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()

        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = acepta, onCheckedChange = {acepta = it})
            Text("Acepta los terminos")
        }

        Text("Modalidad")
        for(opcion in opciones){
            Row(verticalAlignment = Alignment.CenterVertically) {
                //RadioButton(selected = opcion=modalidad, onClick = {modalidad=opcion})
            }
        }
        Button(onClick = {mensaje = "tonto el que lo lea"}) {
            Text("Registrarse")
        }

    }



}