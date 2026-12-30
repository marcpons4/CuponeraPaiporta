package com.example.cuponerapaiporta.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cuponerapaiporta.R

@Composable
fun BarraInferior(onHomeClick: () -> Unit, onComerciosClick: () -> Unit,
                  onCuponesClick: () -> Unit, onPerfilClick: () -> Unit){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ElementoBarraInferior(
            texto = "Inicio",
            icono = R.drawable.home_24dp_e3e3e3_fill0_wght400_grad0_opsz24,
            onClick = onHomeClick,
            modifier = Modifier.weight(1f)
        )
        ElementoBarraInferior(
            texto = "Comercios",
            icono = R.drawable.storefront_24dp_e3e3e3_fill0_wght400_grad0_opsz24,
            onClick = onComerciosClick,
            modifier = Modifier.weight(1f)
        )
        ElementoBarraInferior(
            texto = "Cupones",
            icono = R.drawable.local_activity_24dp_e3e3e3_fill0_wght400_grad0_opsz24,
            onClick = onCuponesClick,
            modifier = Modifier.weight(1f)
        )
        ElementoBarraInferior(
            texto = "Perfil",
            icono = R.drawable.baseline_person_24,
            onClick = onPerfilClick,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun ElementoBarraInferior(
    texto: String,
    icono: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TextButton(
        onClick = onClick,
        modifier = modifier
            .height(64.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Icon(
                painter = painterResource(icono),
                contentDescription = texto,
                modifier = Modifier.size(26.dp),
                tint = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = texto,
                fontSize = 14.sp,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}