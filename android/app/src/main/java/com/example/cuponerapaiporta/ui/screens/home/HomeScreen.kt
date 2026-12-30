package com.example.cuponerapaiporta.ui.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cuponerapaiporta.R
import com.example.cuponerapaiporta.ui.components.ComercioCard
import com.example.cuponerapaiporta.ui.components.CuponCard

@Composable
fun HomeScreen(onComerciosClick: () -> Unit, onCuponesClick: () -> Unit){
    Column(modifier = Modifier.fillMaxSize()) {
        Row(Modifier.padding(start = 10.dp)) {
            Text("Comercios", fontSize = 40.sp)
            Spacer(Modifier.padding(7.dp))
            TextButton(onClick = onComerciosClick) {
                Text("Ver todos")
            }
        }
        Spacer(Modifier.padding(10.dp))
        ComercioCard(nombre = "PHONE HOUSE", imagen = R.drawable.ic_launcher_background)
        Spacer(Modifier.padding(25.dp))
        Row(Modifier.padding(start = 10.dp)) {
            Text("Cupones", fontSize = 40.sp)
            Spacer(Modifier.padding(7.dp))
            TextButton(onClick = onCuponesClick) {
                Text("Ver todos")
            }
        }
        Spacer(Modifier.padding(10.dp))
        CuponCard(nombre = "APP INFORMÁTICA", imagen = R.drawable.ic_launcher_background, descuento = "15.99€")
    }
}