package tm.oazis.app.ui.screen.robotdetail

import tm.oazis.app.data.model.Robot

data class RobotDetailState(
    val isLoading: Boolean = true,
    val selected: Robot? = null,
    val fleet: List<Robot> = emptyList(),
)
