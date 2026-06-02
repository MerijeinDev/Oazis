package tm.oazis.app.data.repository

import kotlinx.coroutines.flow.Flow
import tm.oazis.app.data.model.Robot
import tm.oazis.app.data.model.StationModule
import tm.oazis.app.data.model.StationOverview

interface OazisRepository {
    fun login(username: String, password: String): Boolean
    fun modules(): Flow<List<StationModule>>
    fun stationOverview(): Flow<StationOverview>
    fun robots(): Flow<List<Robot>>
    fun robot(id: String): Flow<Robot?>
    fun fleetHealth(): Flow<Float>
    fun currentTask(): Flow<String>
}
