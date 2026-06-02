package tm.oazis.app.data.model

data class StationOverview(
    val modulesOnline: Int,
    val modulesTotal: Int,
    val avgTemperatureC: Double,
    val powerPercent: Int,
    val summaryHeadline: String,
)
