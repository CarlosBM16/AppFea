package com.example.appfea

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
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

@Composable
fun SegundaPantalla() {
    val nombres = listOf(
        "Iván", "Carlos", "Salvador", "Víctor", "Mauricio",
        "Elena", "Lucía", "Javier", "Alicia", "Pedro",
        "María", "Sergio", "Ana", "Pablo", "Laura",
        "Diego", "Marta", "Raúl", "Claudia", "Héctor"
    )
    val context = LocalContext.current
    
    Box(
        modifier = Modifier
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
                Text(
                    text = nombre
                )
            }

            item {
                Image(
                    painter = painterResource(R.drawable.pixnio),
                    contentDescription = "Imagen  de un paisaje"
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

@Preview(showBackground = true)
@Composable
fun SegundaPantallaPreview() {
    AppFeaTheme {
        SegundaPantalla()
    }
}