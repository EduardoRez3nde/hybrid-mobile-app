package com.rezende.hybrid_service_app_frontend.ui.socialIcon

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Composable que exibe uma linha horizontal com ícones de login social.
 *
 * Atualmente suporta Facebook, Google e LinkedIn.
 * Cada ícone é representado pela primeira letra do nome da rede social dentro de um círculo.
 */
@Composable
fun SocialLoginRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SocialIcon("Facebook")
        SocialIcon("Google")
        SocialIcon("LinkedIn")
    }
}

/**
 * Composable que exibe um ícone social individual.
 *
 * @param name Nome da rede social. Apenas a primeira letra será exibida como representação do ícone.
 */
@Composable
fun SocialIcon(name: String) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Text(
            name.first().toString(),
            color = Color.Black,
            fontWeight = FontWeight.Bold
        )
    }
}
