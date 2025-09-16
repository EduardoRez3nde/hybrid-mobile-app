package com.rezende.hybrid_service_app_frontend.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rezende.hybrid_service_app_frontend.ui.dashboard.Trip

/**
 * Composable que representa um cartão de corrida (Trip),
 * exibindo horário, origem e destino, valor, forma de pagamento
 * e a avaliação com estrelas.
 *
 * @param trip Objeto [Trip] que contém os dados da corrida.
 */
@Composable
fun TripCard(trip: Trip) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.Black)
            .border(1.dp, Color(0xFFFFC107), RoundedCornerShape(12.dp))
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = "7:15 AM", color = Color.White, fontWeight = FontWeight.Bold)

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Ikeja - Island", color = Color.White, fontSize = 14.sp)
                Spacer(modifier = Modifier.width(6.dp))
                RatingStars(4)
            }
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(text = "₦500", color = Color.White, fontWeight = FontWeight.Bold)
            Text(text = "Cash", color = Color.Gray, fontSize = 12.sp)
        }
    }
}

/**
 * Composable que exibe estrelas de avaliação da corrida.
 *
 * @param rating Número de estrelas preenchidas (de 0 a 5).
 */
@Composable
fun RatingStars(rating: Int) {
    Row {
        repeat(5) { index ->
            val color = if (index < rating) Color.Yellow else Color.Gray
            Icon(
                painter = painterResource(id = android.R.drawable.btn_star_big_on),
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}
