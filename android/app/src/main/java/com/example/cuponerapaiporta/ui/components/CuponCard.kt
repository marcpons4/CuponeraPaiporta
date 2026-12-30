package com.example.cuponerapaiporta.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.cuponerapaiporta.R

@Composable
fun CuponCard(nombre : String, imagen : Int, descuento : String){
    val interactionSource = remember { MutableInteractionSource() }
    Row(
        modifier = Modifier
            .width(400.dp)
            .height(150.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(12.dp)
            .clickable(enabled = true, onClick = {}, interactionSource = interactionSource, indication = null),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Image(painter = painterResource(imagen), contentDescription = "Imagen $nombre",
            modifier = Modifier
                .size(width = 110.dp, height = 120.dp)
                .clip(RoundedCornerShape(10.dp)),
            contentScale = ContentScale.Crop)
        Spacer(modifier = Modifier.padding(15.dp))
        Column(modifier = Modifier.weight(1f).fillMaxHeight(), verticalArrangement = Arrangement.SpaceBetween) {
            Text(nombre, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleMedium,)
            Text(descuento, maxLines = 1, style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                overflow = TextOverflow.Ellipsis)
            Button(onClick = {}) {
                Text("Canjear")
            }
        }
        Spacer(Modifier.padding(10.dp))
        IconButton(onClick = {}, enabled = true) {
            Icon(painter = painterResource(R.drawable.outline_arrow_forward_ios_24),
                contentDescription = "Flecha pulsable")
        }
    }
}