package com.example.cuponerapaiporta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.fontResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.example.cuponerapaiporta.ui.MainScreen
import com.example.cuponerapaiporta.ui.components.BarraInferior
import com.example.cuponerapaiporta.ui.components.BarraSuperior
import com.example.cuponerapaiporta.ui.navigation.AppNavigation
import com.example.cuponerapaiporta.ui.theme.CuponeraPaiportaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CuponeraPaiportaTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CuponeraPaiportaTheme {
        Greeting("Android")
    }
}