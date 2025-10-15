package com.example.hooksactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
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
                    Activity2_05Screen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/**
 * Custom Hook (Composable Reutilizable) para manejar un estado booleano de encendido/apagado.
 * Retorna el valor actual y una función para alternarlo.
 */
@Composable
fun useToggle(initialValue: Boolean = false): Pair<Boolean, () -> Unit> {
    var isToggled by remember { mutableStateOf(initialValue) }
    val toggle: () -> Unit = { isToggled = !isToggled }
    return Pair(isToggled, toggle)
}

@Composable
fun Activity2_05Screen(modifier: Modifier = Modifier) {
    // Uso del Custom Hook: isLightOn y toggleLight son estados y acciones encapsuladas
    val (isLightOn, toggleLight) = useToggle(initialValue = false)

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (isLightOn) "¡LA LUZ ESTÁ ENCENDIDA!" else "La luz está apagada...",
            modifier = Modifier.padding(24.dp)
        )

        Button(
            onClick = toggleLight
        ) {
            Text(if (isLightOn) "Apagar Luz" else "Encender Luz")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Activity2_05Preview() {
    HooksActivityTheme {
        Activity2_05Screen()
    }
}