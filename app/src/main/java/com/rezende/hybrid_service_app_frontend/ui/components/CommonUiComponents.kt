package com.rezende.hybrid_service_app_frontend.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


/**
 * Composable que representa um filtro em forma de chip (botão estilizado),
 * usado para seleção de períodos ou categorias.
 *
 * @param text Texto exibido dentro do chip.
 * @param isSelected Define se o chip está selecionado (true → fundo preto, false → fundo cinza escuro).
 * @param onClick Ação executada ao clicar no chip.
 */
@Composable
fun FilterChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(if (isSelected) Color.Black else Color.DarkGray)
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() }
    ) {
        Text(text = text, color = Color.White, fontSize = 14.sp)
    }
}

/**
 * Composable que exibe uma estatística em forma de caixa,
 * contendo um valor em destaque e um rótulo abaixo.
 *
 * @param value Valor principal a ser exibido (ex: "22", "11h", "₦5,000").
 * @param label Texto descritivo do valor (ex: "Trips", "Online", "Earned").
 */
@Composable
fun StatBox(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(text = label, fontSize = 14.sp)
    }
}
