package tm.oazis.app.ui.screen.dashboard

import tm.oazis.app.data.model.StationModule
import tm.oazis.app.data.model.StationOverview

data class DashboardState(
    val isLoading: Boolean = true,
    val modules: List<StationModule> = emptyList(),
    val overview: StationOverview? = null,
)
