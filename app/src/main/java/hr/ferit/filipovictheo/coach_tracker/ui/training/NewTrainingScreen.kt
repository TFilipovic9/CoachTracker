package hr.ferit.filipovictheo.coach_tracker.ui.training

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import hr.ferit.filipovictheo.coach_tracker.Routes
import hr.ferit.filipovictheo.coach_tracker.ui.AppViewModel
import hr.ferit.filipovictheo.coach_tracker.ui.ClickableFormField
import hr.ferit.filipovictheo.coach_tracker.ui.FormField
import hr.ferit.filipovictheo.coach_tracker.ui.PillButton
import hr.ferit.filipovictheo.coach_tracker.ui.TopBar

@Composable
fun NewTrainingScreen(viewModel: AppViewModel, navController: NavController) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var selectedPlayersForTraining by remember { mutableStateOf<List<String>>(emptyList()) }

    LaunchedEffect(key1 = navController.currentBackStackEntry) {
        val result = navController.currentBackStackEntry?.savedStateHandle?.get<List<String>>("selectedPlayers")
        if (result != null) {
            selectedPlayersForTraining = result
            navController.currentBackStackEntry?.savedStateHandle?.remove<List<String>>("selectedPlayers")
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFC9C9C9))
    ) {
        TopBar(navController = navController, true)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 88.dp, start = 24.dp, end = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FormField("Title", title) { title = it }
            FormField("Description", description) { description = it }
            FormField("Date", date) { date = it }
            ClickableFormField(
                label = "Players attendance",
                value = if (selectedPlayersForTraining.isEmpty()) "Select Players" else "${selectedPlayersForTraining.size} players selected",
                onClick = { navController.navigate(Routes.SELECT_PLAYERS) }
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            PillButton("Save", true) {
                viewModel.addTraining(title, description, date, selectedPlayersForTraining)
                navController.popBackStack()
            }
            PillButton("Discard", false) {
                navController.popBackStack()
            }
        }
    }
}