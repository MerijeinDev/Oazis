package tm.oazis.app.data.model

enum class ModuleStatus { Active, CriticalError, Warning }

data class StationModule(
    val id: String,
    val name: String,
    val subtitle: String,
    val status: ModuleStatus,
    val progress: Float,
    val temperatureC: Int,
    val targetTemperatureC: Int,
)
