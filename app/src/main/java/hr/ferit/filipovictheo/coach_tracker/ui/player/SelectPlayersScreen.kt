package hr.ferit.filipovictheo.coach_tracker.ui.player

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import hr.ferit.filipovictheo.coach_tracker.data.model.Player
import hr.ferit.filipovictheo.coach_tracker.ui.AppViewModel
import hr.ferit.filipovictheo.coach_tracker.ui.PillButton
import hr.ferit.filipovictheo.coach_tracker.ui.TopBar

@Composable
fun SelectPlayersScreen(viewModel: AppViewModel, navController: NavController) {
    val allPlayers = viewModel.playersData

    var selectedPlayers by remember { mutableStateOf<Set<String>>(emptySet()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFC9C9C9))
    ) {
        TopBar(navController = navController)

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 72.dp, start = 24.dp, end = 24.dp, bottom = 88.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFFF1E9F6))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(allPlayers) { player ->
                SelectablePlayerRow(
                    player,
                    isSelected = player.name in selectedPlayers,
                    onPlayerToggled = {
                        selectedPlayers = if (player.name in selectedPlayers) {
                            selectedPlayers - player.name
                        } else {
                            selectedPlayers + player.name
                        }
                    }
                )
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            PillButton("Save", true) {
                navController.previousBackStackEntry?.savedStateHandle?.set(
                    "selectedPlayers",
                    selectedPlayers.toList()
                )
                navController.popBackStack()
            }
            PillButton("Discard", false) {
                navController.popBackStack()
            }
        }
    }
}

@Composable
fun SelectablePlayerRow(
    player: Player,
    isSelected: Boolean,
    onPlayerToggled: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onPlayerToggled() }
            .padding(vertical = 8.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = isSelected,
            onCheckedChange = { onPlayerToggled() }
        )

        Spacer(Modifier.width(8.dp))

        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(Color.DarkGray.copy(alpha = 0.35f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = player.number,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }

        Spacer(Modifier.width(12.dp))

        Text(text = player.name, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}
