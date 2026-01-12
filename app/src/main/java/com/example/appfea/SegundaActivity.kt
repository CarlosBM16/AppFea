package com.example.appfea

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appfea.ui.theme.AppFeaTheme

class SegundaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppFeaTheme {
                SegundaPantalla()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SegundaPantalla() {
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
                title = { Text("Segunda Pantalla") },
                navigationIcon = {
                    IconButton(onClick = { (context as? ComponentActivity)?.finish() }) {
                        Icon(painterResource(R.drawable.baseline_arrow_back_ios_24), "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val intent = Intent(context, MainActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                        context.startActivity(intent)
                    }) {
                        Icon(painterResource(R.drawable.baseline_home_24), "Ir al inicio")
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                IconButton(onClick = {
                    val intent = Intent(context, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    context.startActivity(intent)
                }, modifier = Modifier.weight(1f)) {
                    Icon(painterResource(R.drawable.baseline_home_24), "Inicio")
                }

                IconButton(onClick = {
                }, modifier = Modifier.weight(1f)) {
                    Icon(painterResource(R.drawable.baseline_format_list_bulleted_24), "Pantalla 2")
                }

                IconButton(onClick = {
                    val intent = Intent(context, TerceraActivity::class.java)
                    context.startActivity(intent)
                }, modifier = Modifier.weight(1f)) {
                    Icon(painterResource(R.drawable.music_note_24px), "Música")
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxWidth()
                .background(Color.Blue)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            LazyRow(
                modifier = Modifier
                    .background(Color.Blue)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                items(nombres) { nombre ->
                    Text(text = nombre, color = Color.White, modifier = Modifier.padding(8.dp))
                }

                item {
                    Image(
                        painter = painterResource(R.drawable.pixnio),
                        contentDescription = "Imagen de un paisaje"
                    )
                }

                item {
                    ElevatedButton(
                        onClick = {
                            (context as? ComponentActivity)?.finish()
                        }
                    ) {
                        Text("Volver")
                    }
                }
            }
        }
    }
}