package tm.oazis.app.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import tm.oazis.app.data.model.ModuleStatus
import tm.oazis.app.data.model.Robot
import tm.oazis.app.data.model.RobotStatus
import tm.oazis.app.data.model.StationModule
import tm.oazis.app.data.model.StationOverview

class MockOazisRepository : OazisRepository {

    private val modules = listOf(
        StationModule(
            id = "life-support",
            name = "Life Support",
            subtitle = "Active",
            status = ModuleStatus.Active,
            progress = 0.15f,
            temperatureC = 21,
            targetTemperatureC = 22,
        ),
        StationModule(
            id = "hydroponics",
            name = "Hydroponics",
            subtitle = "Active",
            status = ModuleStatus.Active,
            progress = 0.75f,
            temperatureC = 24,
            targetTemperatureC = 24,
        ),
        StationModule(
            id = "vogon-poetry",
            name = "Vogon Poetry",
            subtitle = "Critical Error",
            status = ModuleStatus.CriticalError,
            progress = 0.0f,
            temperatureC = 14,
            targetTemperatureC = 14,
        ),
        StationModule(
            id = "mostly-harmless",
            name = "Mostly Harmless",
            subtitle = "Active",
            status = ModuleStatus.Active,
            progress = 0.50f,
            temperatureC = 18,
            targetTemperatureC = 18,
        ),
    )

    private val robots = listOf(
        Robot("alpha", "01", "Alpha", RobotStatus.Active, battery = 0.95f, health = 1.0f, mapX = 0.35f, mapY = 0.45f),
        Robot("beta", "02", "Beta", RobotStatus.Scanning, battery = 0.65f, health = 0.80f, mapX = 0.20f, mapY = 0.20f),
        Robot("gamma", "03", "Gamma", RobotStatus.Maintenance, battery = 0.30f, health = 0.40f, mapX = 0.30f, mapY = 0.30f),
        Robot("delta", "04", "Delta", RobotStatus.Idle, battery = 0.88f, health = 0.90f, mapX = 0.70f, mapY = 0.60f),
        Robot("epsilon", "05", "Epsilon", RobotStatus.CriticalError, battery = 0.10f, health = 0.10f, mapX = 0.55f, mapY = 0.25f),
        Robot("zeta", "06", "Zeta", RobotStatus.Charging, battery = 0.15f, health = 0.60f, mapX = 0.75f, mapY = 0.70f),
    )

    private val overview = StationOverview(
        modulesOnline = 10,
        modulesTotal = 10,
        avgTemperatureC = 15.8,
        powerPercent = 55,
        summaryHeadline = "With Some Issue",
    )

    override fun login(username: String, password: String): Boolean =
        username.equals("1admin", ignoreCase = true) && password == "1admin"

    override fun modules(): Flow<List<StationModule>> = flowOf(modules)

    override fun stationOverview(): Flow<StationOverview> = flowOf(overview)

    override fun robots(): Flow<List<Robot>> = flowOf(robots)

    override fun robot(id: String): Flow<Robot?> =
        flowOf(robots).map { list -> list.firstOrNull { it.id == id } }

    override fun fleetHealth(): Flow<Float> = flowOf(1.0f)

    override fun currentTask(): Flow<String> = flowOf("Active")
}
