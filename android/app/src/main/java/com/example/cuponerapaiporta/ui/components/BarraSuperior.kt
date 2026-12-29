package com.example.cuponerapaiporta.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.cuponerapaiporta.R

@Composable
fun BarraSuperior(onSearchClick: () -> Unit, onMenuClick: () -> Unit){
    Row(modifier = Modifier.fillMaxSize().padding(top = 5.dp, bottom = 10.dp, start = 5.dp, end = 5.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
        Image(painter = painterResource(R.drawable.logoayto),
            contentDescription = "Logo del ayuntamiento de paiporta",
            modifier = Modifier.width(200.dp).height(100.dp))
        Spacer(Modifier.padding(20.dp))
        IconButton(onClick = onSearchClick) {
            Icon(painterResource(R.drawable.baseline_search_24),
                contentDescription = "Hacer búsqueda")
        }
        Spacer(Modifier.padding(5.dp))
        IconButton(onClick = onMenuClick) {
            Icon(painterResource(R.drawable.baseline_menu_24),
                contentDescription = "Menú")
        }

    }
}