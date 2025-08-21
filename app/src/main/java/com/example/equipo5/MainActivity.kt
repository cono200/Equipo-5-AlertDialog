package com.example.equipo5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.equipo5.ui.theme.Equipo5Theme
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Equipo5Theme {
                EncuestaScreen()
            }
        }
    }
}

@Composable
fun EncuestaScreen() {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var deporte by remember { mutableStateOf(false) }
    var musica by remember { mutableStateOf(false) }
    var lectura by remember { mutableStateOf(false) }
    var mostrarDialogo by remember { mutableStateOf(false) }
    var resumen by remember { mutableStateOf("") }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("¿Qué actividades te gustan?", style = MaterialTheme.typography.titleMedium)

            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked = deporte, onCheckedChange = { deporte = it })
                Text("Hacer deporte")
            }

            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked = musica, onCheckedChange = { musica = it })
                Text("Escuchar música")
            }

            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked = lectura, onCheckedChange = { lectura = it })
                Text("Leer libros")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                val seleccionadas = mutableListOf<String>()
                if (deporte) seleccionadas.add("Hacer deporte")
                if (musica) seleccionadas.add("Escuchar música")
                if (lectura) seleccionadas.add("Leer libros")

                if (seleccionadas.isEmpty()) {
                    Toast.makeText(context, "Selecciona al menos una opción", Toast.LENGTH_SHORT).show()
                } else {
                    resumen = seleccionadas.joinToString("\n")
                    mostrarDialogo = true
                }
            }) {
                Text("Enviar respuestas")
            }

            if (mostrarDialogo) {
                AlertDialog(
                    onDismissRequest = { mostrarDialogo = false },
                    title = { Text("Resumen de respuestas") },
                    text = { Text(resumen) },
                    confirmButton = {
                        TextButton(onClick = {
                            mostrarDialogo = false
                            scope.launch {
                                snackbarHostState.showSnackbar("Respuestas enviadas")
                            }
                        }) {
                            Text("OK")
                        }
                    }
                )
            }
        }
    }
}
