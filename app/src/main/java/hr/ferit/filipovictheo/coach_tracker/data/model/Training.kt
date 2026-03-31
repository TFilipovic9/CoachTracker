package hr.ferit.filipovictheo.coach_tracker.data.model

data class Training(
    var id: String = "",
    val title: String = "",
    val description: String = "",
    val date: String = "",
    val playersAttendance: List<String> = emptyList()
)
