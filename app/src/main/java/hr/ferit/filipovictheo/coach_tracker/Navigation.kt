package hr.ferit.filipovictheo.coach_tracker

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import hr.ferit.filipovictheo.coach_tracker.ui.AppViewModel
import hr.ferit.filipovictheo.coach_tracker.ui.HomeScreen
import hr.ferit.filipovictheo.coach_tracker.ui.match.MatchesScreen
import hr.ferit.filipovictheo.coach_tracker.ui.match.NewMatchScreen
import hr.ferit.filipovictheo.coach_tracker.ui.player.NewPlayerScreen
import hr.ferit.filipovictheo.coach_tracker.ui.training.NewTrainingScreen
import hr.ferit.filipovictheo.coach_tracker.ui.player.PlayersScreen
import hr.ferit.filipovictheo.coach_tracker.ui.player.SelectPlayersScreen
import hr.ferit.filipovictheo.coach_tracker.ui.training.TrainingScreen

@Composable
fun Navigation(viewModel: AppViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) { HomeScreen(viewModel = viewModel, navController = navController) }
        composable(Routes.PLAYERS) { PlayersScreen(viewModel = viewModel, navController = navController) }
        composable(Routes.NEW_PLAYER) { NewPlayerScreen(viewModel = viewModel, navController = navController) }
        composable(Routes.MATCHES) { MatchesScreen(viewModel = viewModel, navController = navController) }
        composable(Routes.NEW_MATCH) { NewMatchScreen(viewModel = viewModel, navController = navController) }
        composable(Routes.TRAININGS) { TrainingScreen( viewModel = viewModel,navController = navController) }
        composable(Routes.NEW_TRAINING) { NewTrainingScreen( viewModel = viewModel,navController = navController) }
        composable(Routes.SELECT_PLAYERS) { SelectPlayersScreen( viewModel = viewModel,navController = navController) }
    }
}
