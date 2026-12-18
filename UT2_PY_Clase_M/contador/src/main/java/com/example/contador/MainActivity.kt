package com.example.contador

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.HorizontalAlignmentLine
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contador.ui.theme.UT2_PY_Clase_MTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UT2_PY_Clase_MTheme {
                PantallaContador()
            }
        }
    }



    override fun onDestroy(){
        super.onDestroy()
        Log.d("Contador", "onDestroy")
    }


    override fun onStart(){
        super.onStart()
        Log.d("Contador", "onStart")
    }



    override fun onResume(){
        super.onResume()
        Log.d("Contador", "onResume")
    }

    override fun onPause(){ super.onPause()
        Log.d("Contador", "onPause")
    }

    override fun onStop(){
        super.onStop()
        Log.d("Contador", "onStop")
    }

    override fun onRestart(){
        super.onRestart()
        Log.d("Contador", "onRestart")
    }


}

@Composable
fun PantallaContador(modifier: Modifier = Modifier) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Contador(
            modifier = Modifier
                .padding(innerPadding)
                .imePadding()
        )
    }
}

@Composable
fun Contador(modifier: Modifier = Modifier) {

    Log.d("MiApp", "contador de pulsaciones")
    var numero by rememberSaveable { mutableStateOf(0) }
    var pulsaciones by rememberSaveable { mutableStateOf(0) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Contador de Marcos B",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp

        )


        Text(
            text = "$numero",
            fontWeight = FontWeight.Bold,
            fontSize = 48.sp
        )


        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = {
                numero--
                pulsaciones++
            }) {
                Text(
                    text = "Restar"
                )
            }



            Button(onClick = {
                numero++
                pulsaciones++
            }) {
                Text(
                    text = "Sumar"
                )
            }
        }


        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedButton(onClick = {
                numero = 0
                pulsaciones++
            }) {
                Text(
                    text = "Reiniciar"
                )
            }
        }

        Text(
            text = "Pulsaciones de Marcos: $pulsaciones",
            fontSize = 20.sp
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContadorPreview() {
    UT2_PY_Clase_MTheme {
        PantallaContador()
    }
}