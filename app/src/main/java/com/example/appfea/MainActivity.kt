package com.example.appfea

import android.content.Intent
import android.os.Bundle
import android.provider.CalendarContract
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appfea.ui.theme.AppFeaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppFeaTheme {
                PrimeraPantalla()
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrimeraPantalla() {
    val nombres = listOf(
        "Iván", "Carlos", "Salvador", "Víctor", "Mauricio",
        "Elena", "Lucía", "Javier", "Alicia", "Pedro",
        "María", "Sergio", "Ana", "Pablo", "Laura",
        "Diego", "Marta", "Raúl", "Claudia", "Héctor"
    )
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("APP fea") },
                navigationIcon = {
                    IconButton(onClick = {
                        (context as? ComponentActivity)?.finish()
                    }) {
                        Icon(
                            painterResource(R.drawable.baseline_arrow_back_ios_24),
                            contentDescription = "Volver"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val intent = Intent(context, MainActivity::class.java)
                        // Flag para no apilar muchas MainActivities si ya estamos en una
                        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                        context.startActivity(intent)
                    }) {
                        Icon(
                            painterResource(R.drawable.baseline_home_24),
                            contentDescription = "Ir al inicio"
                        )
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                IconButton(onClick = {
                    val intent = Intent(context, MainActivity::class.java)
                    // Flag para no apilar muchas MainActivities si ya estamos en una
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    context.startActivity(intent)
                }, modifier = Modifier.weight(1f)) {
                    Icon(painterResource(R.drawable.baseline_home_24), contentDescription = "Inicio")
                }

                IconButton(onClick = {
                    val intent = Intent(context, SegundaActivity::class.java)
                    context.startActivity(intent)
                }, modifier = Modifier.weight(1f)) {
                    Icon(painterResource(R.drawable.baseline_format_list_bulleted_24), contentDescription = "Pantalla 2")
                }

                IconButton(onClick = {
                    val intent = Intent(context, TerceraActivity::class.java)
                    context.startActivity(intent)
                }, modifier = Modifier.weight(1f)) {
                    Icon(painterResource(R.drawable.music_note_24px), contentDescription = "Música")
                }
            }
        }
    ) { padding ->
        LazyColumn (
            modifier = Modifier
                .padding(padding)
                .background(Color.Red)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            items(nombres) { nombre ->
                Text(nombre)
            }

            item {
                Image(
                    painter = painterResource(R.drawable.pixnio),
                    contentDescription = "Imagen de un paisaje"
                )
            }

            item {
                Button(
                    onClick = {
                        val intent = Intent(context, SegundaActivity::class.java)
                        context.startActivity(intent)
                    },
                    modifier = Modifier.padding(8.dp)
                ) {
                    Text("Siguiente pantalla")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PrimeraPantallaPreview() {
    AppFeaTheme {
        PrimeraPantalla()
    }
}