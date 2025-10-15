package com.example.hooksactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hooksactivity.ui.theme.HooksActivityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HooksActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Llamada al componente principal de la actividad 2.01
                    Activity2_01Screen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Activity2_01Screen(modifier: Modifier = Modifier) {
    // Hook de Estado: Similar a useState en React
    var count by remember { mutableStateOf(0) }

    // Hook de Efecto: Similar a useEffect con array de dependencias vacío (solo al montar)
    LaunchedEffect(Unit) {
        println("Componente 2.01 montado por primera vez!")
        // En una app real, aquí se cargarían datos iniciales
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Valor Actual: $count",
            modifier = Modifier.padding(24.dp)
        )

        Button(
            onClick = { count++ },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Incrementar Contador (State)")
        }

        // Este Text se actualizará cada vez que 'count' cambie
        Text("Mensaje: El estado ha sido actualizado ${if (count > 0) count else ""}")
    }
}

@Preview(showBackground = true)
@Composable
fun Activity2_01Preview() {
    HooksActivityTheme {
        Activity2_01Screen()
    }
}