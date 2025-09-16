package com.rezende.hybrid_service_app_frontend.ui.dashboard

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rezende.hybrid_service_app_frontend.ui.components.FilterChip
import com.rezende.hybrid_service_app_frontend.ui.components.StatBox
import com.rezende.hybrid_service_app_frontend.ui.components.TripCard

/**
 * Tela principal do painel do motorista.
 *
 * @param viewModel ViewModel responsável pela lógica da tela (atualmente não implementado).
 *
 * Estrutura:
 * - HeaderSection: Cabeçalho com menu, horário e avatar.
 * - StatsSection: Filtros (Hoje, Semana, Mês, etc.) e estatísticas.
 * - TripsList: Lista das corridas realizadas conforme filtro selecionado.
 */
@Composable
fun DriverDashboardScreen(viewModel: DriverDashboardViewModel) {
    var selectedTab by remember { mutableStateOf("Today") }

    Column(modifier = Modifier.fillMaxSize()) {
        HeaderSection()
        StatsSection(selectedTab) { selectedTab = it }
        TripsList(selectedTab)
    }
}

/**
 * Cabeçalho do dashboard.
 *
 * Contém:
 * - Ícone de menu lateral.
 * - Horário atual (estático por enquanto).
 * - Avatar/círculo representando o usuário.
 */
@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFC107))
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_menu_sort_by_size),
            contentDescription = "Menu",
            tint = Color.Black
        )
        Text(
            text = "1:20 PM",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.Gray)
        )
    }
}

/**
 * Seção de estatísticas do motorista.
 *
 * Contém:
 * - Tabs (Hoje, Semana, Mês, Total).
 * - Estatísticas de viagens, horas online e ganhos.
 *
 * @param selectedTab Aba atualmente selecionada.
 * @param onTabSelected Callback chamado ao trocar de aba.
 */
@Composable
fun StatsSection(selectedTab: String, onTabSelected: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFC107))
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("Today", "Week", "Month", "All time").forEach { tab ->
                FilterChip(text = tab, isSelected = tab == selectedTab) {
                    onTabSelected(tab)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            when (selectedTab) {
                "Today" -> {
                    StatBox("22", "Trips")
                    StatBox("11 hrs", "Online")
                    StatBox("₦5000", "Earned")
                }
                "Week" -> {
                    StatBox("120", "Trips")
                    StatBox("65 hrs", "Online")
                    StatBox("₦35000", "Earned")
                }
                "Month" -> {
                    StatBox("420", "Trips")
                    StatBox("210 hrs", "Online")
                    StatBox("₦150000", "Earned")
                }
                "All time" -> {
                    StatBox("5000", "Trips")
                    StatBox("2400 hrs", "Online")
                    StatBox("₦3,000,000", "Earned")
                }
            }
        }
    }
}

/**
 * Lista de corridas exibidas conforme a aba selecionada.
 *
 * @param selectedTab Aba selecionada que define a quantidade de corridas exibidas.
 */
@Composable
fun TripsList(selectedTab: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(12.dp)
    ) {
        Text(
            text = "Trips $selectedTab",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        val tripsCount = when (selectedTab) {
            "Today" -> 7
            "Week" -> 15
            "Month" -> 30
            else -> 50
        }
        repeat(tripsCount) {
            TripCard(
                Trip(
                    id = "trip-10",
                    startTime = "7:15 AM",
                    origin = "Ikeja",
                    destination = "Island",
                    amount = (1000..5000).random().toDouble(),
                    paymentMethod = if (10 % 2 == 0) "Cash" else "Card",
                    rating = (3..5).random()
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DriverDashboardPreview() {
    DriverDashboardScreen(
        viewModel = TODO()
    )
}
