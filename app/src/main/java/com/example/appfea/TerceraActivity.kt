package com.example.appfea

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.appfea.ui.theme.AppFeaTheme

class TerceraActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppFeaTheme {
                TerceraPantalla()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TerceraPantalla() {
    val context = LocalContext.current

    val mediaPlayer = remember { MediaPlayer.create(context, R.raw.cancionmaiden) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reproductor Musical") },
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
                    val intent = Intent(context, SegundaActivity::class.java)
                    context.startActivity(intent)
                }, modifier = Modifier.weight(1f)) {
                    Icon(painterResource(R.drawable.baseline_format_list_bulleted_24), "Pantalla 2")
                }

                IconButton(onClick = {
                    // No hace nada
                }, modifier = Modifier.weight(1f)) {
                    Icon(painterResource(R.drawable.music_note_24px), "Música")
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Reproduciendo archivo local",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(32.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = { mediaPlayer.start() }) {
                    Text("PLAY")
                }

                Button(onClick = {
                    if (mediaPlayer.isPlaying) {
                        mediaPlayer.pause()
                    }
                }) {
                    Text("PAUSE")
                }
            }
        }
    }

    // Efecto para liberar recursos si se destruye el Composable/Activity
    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer.release()
        }
    }
}