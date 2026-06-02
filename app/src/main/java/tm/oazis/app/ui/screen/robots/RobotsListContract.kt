package tm.oazis.app.ui.screen.robots

import tm.oazis.app.data.model.Robot

data class RobotsListState(
    val isLoading: Boolean = true,
    val fleetHealth: Float = 0f,
    val currentTask: String = "",
    val robots: List<Robot> = emptyList(),
)
