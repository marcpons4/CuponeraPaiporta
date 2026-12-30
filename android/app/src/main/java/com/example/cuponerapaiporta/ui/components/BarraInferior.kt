package com.example.cuponerapaiporta.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cuponerapaiporta.R
import com.example.cuponerapaiporta.ui.navigation.Screen

@Composable
fun BarraInferior(rutaActual : String?, onHomeClick: () -> Unit, onComerciosClick: () -> Unit,
                  onCuponesClick: () -> Unit, onPerfilClick: () -> Unit){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ElementoBarraInferior(
            texto = "Inicio",
            iconoNormal = R.drawable.home_24dp_e3e3e3_fill0_wght400_grad0_opsz24,
            iconoSeleccionado = R.drawable.home_24dp_e3e3e3_fill1_wght400_grad0_opsz24,
            seleccionado = rutaActual == Screen.Home.route,
            onClick = onHomeClick,
            modifier = Modifier.weight(1f)
        )
        ElementoBarraInferior(
            texto = "Comercios",
            iconoNormal = R.drawable.storefront_24dp_e3e3e3_fill0_wght400_grad0_opsz24,
            iconoSeleccionado = R.drawable.storefront_24dp_e3e3e3_fill1_wght400_grad0_opsz24,
            seleccionado = rutaActual == Screen.Comercios.route,
            onClick = onComerciosClick,
            modifier = Modifier.weight(1f)
        )
        ElementoBarraInferior(
            texto = "Cupones",
            iconoNormal = R.drawable.local_activity_24dp_e3e3e3_fill0_wght400_grad0_opsz24,
            iconoSeleccionado = R.drawable.local_activity_24dp_e3e3e3_fill1_wght400_grad0_opsz24,
            seleccionado = rutaActual == Screen.Cupones.route,
            onClick = onCuponesClick,
            modifier = Modifier.weight(1f)
        )
        ElementoBarraInferior(
            texto = "Perfil",
            iconoNormal = R.drawable.person_24dp_e3e3e3_fill0_wght400_grad0_opsz24,
            iconoSeleccionado = R.drawable.person_24dp_e3e3e3_fill1_wght400_grad0_opsz24,
            seleccionado = rutaActual == Screen.Perfil.route,
            onClick = onPerfilClick,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun ElementoBarraInferior(
    texto: String,
    iconoNormal: Int,
    iconoSeleccionado: Int,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    //cambiamos el icono dependiendo de si está seleccionado
    val iconoActual = if (seleccionado) {
        iconoSeleccionado
    } else {
        iconoNormal
    }
    //cambiamos el color del elemento
    val colorActual = if (seleccionado) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    TextButton(
        onClick = onClick,
        modifier = modifier.height(64.dp),
        contentPadding = PaddingValues(0.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(iconoActual),
                contentDescription = texto,
                modifier = Modifier.size(26.dp),
                tint = colorActual
            )
            Text(
                text = texto,
                style = MaterialTheme.typography.labelLarge,
                color = colorActual,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}