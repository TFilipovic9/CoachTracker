package hr.ferit.filipovictheo.coach_tracker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController

@Composable
fun HomeScreen(viewModel: AppViewModel, navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFC9C9C9))
    ) {
        TopBar(navController = navController)

        BottomButtons(
            modifier = Modifier.align(Alignment.BottomCenter),
            navController = navController
        )
    }
}