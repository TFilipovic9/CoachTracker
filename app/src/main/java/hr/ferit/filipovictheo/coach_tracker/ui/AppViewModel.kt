package hr.ferit.filipovictheo.coach_tracker.ui

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import hr.ferit.filipovictheo.coach_tracker.data.model.Match
import hr.ferit.filipovictheo.coach_tracker.data.model.Player
import hr.ferit.filipovictheo.coach_tracker.data.model.Training

class AppViewModel : ViewModel() {
    private val db = Firebase.firestore

    var playersData = mutableStateListOf<Player>()
    var trainingsData = mutableStateListOf<Training>()
    var matchesData = mutableStateListOf<Match>()

    init {
        fetchPlayers()
        fetchTrainings()
        fetchMatches()
    }

    // Fetch Functions
    fun fetchPlayers() {
        playersData.clear()
        db.collection("players")
            .get()
            .addOnSuccessListener { result ->
                for (document in result.documents) {
                    val player = document.toObject(Player::class.java)
                    if (player != null) {
                        player.id = document.id
                        playersData.add(player)
                    }
                }
            }
    }

    fun fetchTrainings() {
        trainingsData.clear()
        db.collection("trainings")
            .get()
            .addOnSuccessListener { result ->
                for (document in result.documents) {
                    val training = document.toObject(Training::class.java)
                    if (training != null) {
                        training.id = document.id
                        trainingsData.add(training)
                    }
                }
            }
    }

    fun fetchMatches() {
        matchesData.clear()
        db.collection("matches")
            .get()
            .addOnSuccessListener { result ->
                for (document in result.documents) {
                    val match = document.toObject(Match::class.java)
                    if (match != null) {
                        match.id = document.id
                        matchesData.add(match)
                    }
                }
            }
    }

    // Add Functions
    fun addPlayer(name: String, number: String, position: String) {
        val newPlayer = Player(name = name, number = number, position = position)
        db.collection("players")
            .add(newPlayer)
            .addOnSuccessListener {
                fetchPlayers() // Refresh data
            }
    }

    fun addTraining(title: String, description: String, date: String, players: List<String>) {
        val newTraining = Training(title = title, description = description, date = date, playersAttendance = players)
        db.collection("trainings")
            .add(newTraining)
            .addOnSuccessListener {
                fetchTrainings() // Refresh data
            }
    }

    fun addMatch(matchup: String, result: String) {
        val newMatch = Match(matchup = matchup, result = result)
        db.collection("matches")
            .add(newMatch)
            .addOnSuccessListener {
                fetchMatches() // Refresh data
            }
    }
}
