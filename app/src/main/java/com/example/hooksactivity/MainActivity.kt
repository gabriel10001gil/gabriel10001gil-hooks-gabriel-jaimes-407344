package com.example.hooksactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hooksactivity.ui.theme.HooksActivityTheme
import kotlinx.coroutines.delay
import java.util.Timer
import java.util.TimerTask

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HooksActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Activity2_03Screen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Activity2_03Screen(modifier: Modifier = Modifier) {
    var seconds by remember { mutableStateOf(0) }

    // Hook de Efecto Desechable: Se usa para efectos con limpieza (cleanup)
    DisposableEffect(Unit) {
        val timer = Timer()
        timer.scheduleAtFixedRate(object : TimerTask() {
            override fun run() {
                // El estado debe ser modificado por la UI thread. Usamos snapshotFlow/coroutine context.
                // En este ejemplo, el timer de Java podría dar problemas sin más coroutines.
                // Una solución más limpia en Compose es usar LaunchedEffect y delay, pero esto ilustra el Cleanup.

                // Por simplicidad para el ejemplo: actualizaremos el estado directamente.
                seconds++
            }
        }, 1000, 1000)

        // Función de Limpieza (Cleanup): Se llama cuando el componente es destruido/sale de la composición.
        onDispose {
            timer.cancel()
            println("Temporizador limpiado y detenido.")
        }
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Tiempo Transcurrido (s): $seconds",
            modifier = Modifier.padding(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Activity2_03Preview() {
    HooksActivityTheme {
        Activity2_03Screen()
    }
}