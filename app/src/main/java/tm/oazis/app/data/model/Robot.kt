package tm.oazis.app.data.model

enum class RobotStatus { Active, Scanning, Maintenance, Idle, CriticalError, Charging }

data class Robot(
    val id: String,
    val code: String,
    val name: String,
    val status: RobotStatus,
    val battery: Float,
    val health: Float,
    val mapX: Float,
    val mapY: Float,
)
