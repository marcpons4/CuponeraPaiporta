package com.example.cuponerapaiporta.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
fun BarraSuperior(onSearchClick: () -> Unit, onProfileClick: () -> Unit){
    Row(modifier = Modifier.fillMaxWidth().padding(top = 5.dp, bottom = 10.dp, start = 5.dp, end = 5.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.Top) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column() {
                Image(painter = painterResource(R.drawable.logoayto),
                    contentDescription = "Logo del ayuntamiento de Paiporta",
                    modifier = Modifier.width(200.dp).height(100.dp))
            }
            Spacer(Modifier.padding(35.dp))
            Column() {
                IconButton(onClick = onSearchClick) {
                    Icon(painterResource(R.drawable.baseline_search_24),
                        contentDescription = "Buscar")
                }
            }
            Spacer(Modifier.padding(5.dp))
            Column() {
                IconButton(onClick = onProfileClick) {
                    Icon(painterResource(R.drawable.person_24dp_e3e3e3_fill0_wght400_grad0_opsz24),
                        contentDescription = "Perfil")
                }
            }
        }
    }
}