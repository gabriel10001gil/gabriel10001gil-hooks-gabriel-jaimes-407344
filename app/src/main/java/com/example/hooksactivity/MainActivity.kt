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
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import com.example.hooksactivity.ui.theme.HooksActivityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HooksActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Activity2_04Screen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Activity2_04Screen(modifier: Modifier = Modifier, lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current) {
    var lifecycleState by remember { mutableStateOf("INICIADO") }

    // Hook que observa el ciclo de vida (similar a componentDidMount + listener)
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                // Actualiza el estado al cambiar el ciclo de vida (onStart, onStop, onResume)
                Lifecycle.Event.ON_START -> lifecycleState = "APLICACIÓN VISIBLE (ON_START)"
                Lifecycle.Event.ON_STOP -> lifecycleState = "APLICACIÓN EN SEGUNDO PLANO (ON_STOP)"
                Lifecycle.Event.ON_RESUME -> lifecycleState = "APLICACIÓN EN PRIMER PLANO (ON_RESUME)"
                else -> {}
            }
        }

        // 1. Añadir el observador (Similar a un useEffect que se dispara al montar)
        lifecycleOwner.lifecycle.addObserver(observer)

        // 2. Limpieza: Remover el observador (Similar a la función de limpieza de useEffect)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Estado del Ciclo de Vida:",
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = lifecycleState,
            modifier = Modifier.padding(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Activity2_04Preview() {
    HooksActivityTheme {
        Activity2_04Screen()
    }
}