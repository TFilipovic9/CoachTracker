package hr.ferit.filipovictheo.coach_tracker.ui.player

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import hr.ferit.filipovictheo.coach_tracker.ui.AppViewModel
import hr.ferit.filipovictheo.coach_tracker.ui.FormField
import hr.ferit.filipovictheo.coach_tracker.ui.PillButton
import hr.ferit.filipovictheo.coach_tracker.ui.TopBar

@Composable
fun NewPlayerScreen(viewModel: AppViewModel, navController: NavController) {
    var name by rememberSaveable { mutableStateOf("") }
    var number by rememberSaveable { mutableStateOf("") }
    var position by rememberSaveable { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFC9C9C9))
    ){
        TopBar(navController = navController)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 88.dp, start = 24.dp, end = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FormField("Name", name) { name = it }
            FormField("Number", number) { number = it }
            FormField("Position", position) { position = it }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            PillButton("Save", true) {
                viewModel.addPlayer(name, number, position)
                navController.popBackStack()
            }
            PillButton("Discard", false) {
                navController.popBackStack()
            }
        }
    }
}