package com.example.campos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
// IMPORTANTE: Asegúrate de tener estos dos imports para el "by"
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campos.ui.theme.CamposTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CamposTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // CORRECCIÓN: Llamamos a tu función, no a "Greeting"
                    Box(modifier = Modifier.padding(innerPadding)) {
                        PantallaFormulario()
                    }
                }
            }
        }
    }
}

@Composable
fun PantallaFormulario() {
    // Si el "by" marca error, revisa los imports de getValue y setValue arriba
    var nombre by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Escribe tu nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Hola, $nombre",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = { nombre = "" },
            modifier = Modifier.padding(top = 10.dp)
        ) {
            Text("Borrar nombre")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewFormulario() {
    CamposTheme {
        PantallaFormulario()
    }
}