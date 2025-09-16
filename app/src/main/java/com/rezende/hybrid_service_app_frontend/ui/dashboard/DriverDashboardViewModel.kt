package com.rezende.hybrid_service_app_frontend.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.rezende.hybrid_service_app_frontend.data.repositories.UserRepository
import com.rezende.hybrid_service_app_frontend.ui.components.StatBox
import com.rezende.hybrid_service_app_frontend.ui.components.TripCard
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Representa os dados de uma corrida (trip).
 *
 * @param id Identificador único da corrida.
 * @param startTime Horário de início da corrida.
 * @param origin Ponto de origem.
 * @param destination Ponto de destino.
 * @param amount Valor cobrado pela corrida.
 * @param paymentMethod Método de pagamento utilizado (ex: "Cash", "Card").
 * @param rating Avaliação do passageiro para o motorista (1 a 5).
 */
data class Trip(
    val id: String,
    val startTime: String,
    val origin: String,
    val destination: String,
    val amount: Double,
    val paymentMethod: String,
    val rating: Int
)

/**
 * Estado da UI do painel do motorista.
 *
 * @param selectedTab Aba atualmente selecionada ("Today", "Week", etc.).
 * @param stats Valores das estatísticas (corridas, horas online, ganhos).
 * @param statLabels Rótulos das estatísticas (ex: "Trips", "Online", "Earned").
 * @param trips Lista de corridas exibidas na tela.
 */
data class DriverDashboardUiState(
    val selectedTab: String = "Today",
    val stats: Triple<String, String, String> = Triple("", "", ""),
    val statLabels: Triple<String, String, String> = Triple("", "", ""),
    val trips: List<Trip> = emptyList()
)

/**
 * Factory responsável por criar instâncias de [DriverDashboardViewModel].
 *
 * @param repository Repositório de usuários injetado no ViewModel.
 */
class DriverDashboardViewModelFactory(private val repository: UserRepository) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DriverDashboardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DriverDashboardViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

/**
 * ViewModel responsável pela lógica do painel do motorista.
 *
 * Gerencia o estado da tela através de [DriverDashboardUiState], contendo:
 * - Aba selecionada
 * - Estatísticas
 * - Lista de corridas
 *
 * @param repository Repositório de dados (não utilizado ainda, mas preparado para integrar com API/banco).
 */
class DriverDashboardViewModel(private val repository: UserRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(DriverDashboardUiState())
    val uiState: StateFlow<DriverDashboardUiState> = _uiState.asStateFlow()

    init {
        // Inicializa a tela com a aba "Today"
        selectTab("Today")
    }

    /**
     * Atualiza a aba selecionada e carrega os dados correspondentes
     * (estatísticas e lista de corridas).
     *
     * @param tab Aba escolhida pelo usuário.
     */
    fun selectTab(tab: String) {
        val newStats = getStatsForTab(tab)
        val newTrips = getTripsForTab(tab)

        _uiState.update { currentState ->
            currentState.copy(
                selectedTab = tab,
                stats = newStats.first,
                statLabels = newStats.second,
                trips = newTrips
            )
        }
    }

    /**
     * Retorna as estatísticas correspondentes à aba selecionada.
     *
     * @param tab Aba selecionada ("Today", "Week", etc.).
     * @return Um par contendo:
     *  - Triple com valores das estatísticas.
     *  - Triple com rótulos das estatísticas.
     */
    private fun getStatsForTab(tab: String): Pair<Triple<String, String, String>, Triple<String, String, String>> {
        val labels = Triple("Trips", "Online", "Earned")
        val stats = when (tab) {
            "Today" -> Triple("22", "11 hrs", "₦5000")
            "Week" -> Triple("120", "65 hrs", "₦35000")
            "Month" -> Triple("420", "210 hrs", "₦150000")
            else -> Triple("5000", "2400 hrs", "₦3,000,000")
        }
        return Pair(stats, labels)
    }

    /**
     * Retorna a lista de corridas correspondente à aba selecionada.
     *
     * @param tab Aba selecionada ("Today", "Week", etc.).
     * @return Lista de [Trip].
     */
    private fun getTripsForTab(tab: String): List<Trip> {
        val tripsCount = when (tab) {
            "Today" -> 7
            "Week" -> 15
            "Month" -> 30
            else -> 50
        }
        return List(tripsCount) { index ->
            Trip(
                id = "trip-$index",
                startTime = "7:15 AM",
                origin = "Ikeja",
                destination = "Island",
                amount = (1000..5000).random().toDouble(),
                paymentMethod = if (index % 2 == 0) "Cash" else "Card",
                rating = (3..5).random()
            )
        }
    }

    /**
     * Composable que exibe as estatísticas do motorista.
     *
     * @param selectedTab Aba selecionada (não usado aqui, mas pode influenciar filtros).
     * @param stats Valores das estatísticas.
     * @param statLabels Rótulos das estatísticas.
     * @param onTabSelected Callback para mudar a aba selecionada.
     */
    @Composable
    private fun StatsSection(
        selectedTab: String,
        stats: Triple<String, String, String>,
        statLabels: Triple<String, String, String>,
        onTabSelected: (String) -> Unit
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatBox(stats.first, statLabels.first)
            StatBox(stats.second, statLabels.second)
            StatBox(stats.third, statLabels.third)
        }
    }

    /**
     * Composable que exibe a lista de corridas.
     *
     * @param selectedTab Aba selecionada (não usado aqui, mas pode influenciar filtros).
     * @param trips Lista de corridas exibida.
     */
    @Composable
    private fun TripsList(selectedTab: String, trips: List<Trip>) {
        LazyColumn {
            items(trips) { trip ->
                TripCard(trip = trip)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
