package tm.oazis.app.ui.screen.robots

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.BatteryStd
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import tm.oazis.app.data.model.Robot
import tm.oazis.app.data.model.RobotStatus
import tm.oazis.app.ui.component.AppHeader
import tm.oazis.app.ui.component.NeonProgressBar
import tm.oazis.app.ui.component.OazisCard
import tm.oazis.app.ui.theme.OazisColors

@Composable
fun RobotsListRoute(
    onOpenRobot: (String) -> Unit,
    viewModel: RobotsListViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    RobotsListScreen(state = state, onOpenRobot = onOpenRobot)
}

@Composable
private fun RobotsListScreen(
    state: RobotsListState,
    onOpenRobot: (String) -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        AppHeader()
        LazyColumn(
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                start = 16.dp, end = 16.dp, top = 4.dp, bottom = 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item { HealthHeader(state.fleetHealth) }
            item { CurrentTaskRow(state.currentTask) }
            items(state.robots, key = { it.id }) { robot ->
                RobotRow(robot = robot, onClick = { onOpenRobot(robot.id) })
            }
        }
    }
}

@Composable
private fun HealthHeader(health: Float) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Filled.Favorite,
                contentDescription = null,
                tint = OazisColors.NeonMint,
                modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                "Health",
                color = OazisColors.TextPrimary,
                style = MaterialTheme.typography.bodyLarge,
            )
            Spacer(Modifier.weight(1f))
            Text(
                "${(health * 100).toInt()}%",
                color = OazisColors.NeonMint,
                style = MaterialTheme.typography.titleMedium,
            )
        }
        Spacer(Modifier.height(8.dp))
        NeonProgressBar(progress = health, color = OazisColors.NeonMint)
    }
}

@Composable
private fun CurrentTaskRow(task: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Outlined.LocationOn,
            contentDescription = null,
            tint = OazisColors.NeonCyan,
            modifier = Modifier.size(16.dp),
        )
        Spacer(Modifier.width(8.dp))
        Text("Current Tack:", color = OazisColors.TextSecondary, style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.width(8.dp))
        Text(task, color = OazisColors.NeonMint, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun RobotRow(robot: Robot, onClick: () -> Unit) {
    OazisCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(OazisColors.NeonCyan.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Outlined.SmartToy,
                    contentDescription = null,
                    tint = OazisColors.NeonCyan,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(robot.name, color = OazisColors.TextPrimary, style = MaterialTheme.typography.titleMedium)
                Text(
                    robot.status.label,
                    color = statusColor(robot.status),
                    style = MaterialTheme.typography.bodySmall,
                )
            }
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                IndicatorRow(
                    icon = Icons.Outlined.BatteryStd,
                    color = batteryColor(robot.battery),
                    label = "${(robot.battery * 100).toInt()}%",
                )
                IndicatorRow(
                    icon = Icons.Filled.Favorite,
                    color = healthColor(robot.health),
                    label = "${(robot.health * 100).toInt()}%",
                )
            }
        }
    }
}

@Composable
private fun IndicatorRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    label: String,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
        Spacer(Modifier.width(4.dp))
        Text(label, color = color, style = MaterialTheme.typography.labelLarge)
    }
}

private val RobotStatus.label: String
    get() = when (this) {
        RobotStatus.Active -> "Active"
        RobotStatus.Scanning -> "Scanning"
        RobotStatus.Maintenance -> "Maintenance"
        RobotStatus.Idle -> "Idle"
        RobotStatus.CriticalError -> "Critical Error"
        RobotStatus.Charging -> "Charging"
    }

internal fun statusColor(status: RobotStatus): Color = when (status) {
    RobotStatus.Active -> OazisColors.NeonMint
    RobotStatus.Scanning -> OazisColors.NeonCyan
    RobotStatus.Maintenance -> OazisColors.NeonAmber
    RobotStatus.Idle -> OazisColors.TextSecondary
    RobotStatus.CriticalError -> OazisColors.NeonRed
    RobotStatus.Charging -> OazisColors.NeonYellow
}

internal fun batteryColor(level: Float): Color = when {
    level >= 0.6f -> OazisColors.NeonMint
    level >= 0.3f -> OazisColors.NeonAmber
    else -> OazisColors.NeonRed
}

internal fun healthColor(level: Float): Color = when {
    level >= 0.6f -> OazisColors.NeonMint
    level >= 0.3f -> OazisColors.NeonAmber
    else -> OazisColors.NeonRed
}
