package tm.oazis.app.ui.navigation

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable data object Login : Route
    @Serializable data object Main : Route
    @Serializable data object Dashboard : Route
    @Serializable data object RobotsList : Route
    @Serializable data class RobotDetail(val robotId: String) : Route
}
