package hr.ferit.filipovictheo.coach_tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import hr.ferit.filipovictheo.coach_tracker.ui.AppViewModel
import hr.ferit.filipovictheo.coach_tracker.ui.theme.CoachTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoachTrackerTheme {
                val viewModel: AppViewModel = viewModel()
                Navigation(viewModel = viewModel)
            }
        }
    }
}