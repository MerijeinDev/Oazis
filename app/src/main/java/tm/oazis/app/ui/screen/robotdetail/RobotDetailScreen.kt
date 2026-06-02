package tm.oazis.app.ui.screen.robotdetail

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.BatteryStd
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf
import tm.oazis.app.data.model.Robot
import tm.oazis.app.data.model.RobotStatus
import tm.oazis.app.ui.component.AppHeader
import tm.oazis.app.ui.component.NeonProgressBar
import tm.oazis.app.ui.component.OazisCard
import tm.oazis.app.ui.screen.robots.batteryColor
import tm.oazis.app.ui.screen.robots.healthColor
import tm.oazis.app.ui.screen.robots.statusColor
import tm.oazis.app.ui.theme.OazisColors

@Composable
fun RobotDetailRoute(
    robotId: String,
    onBack: () -> Unit,
    viewModel: RobotDetailViewModel = koinViewModel(parameters = { parametersOf(robotId) }),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    RobotDetailScreen(state = state, onBack = onBack)
}

@Composable
private fun RobotDetailScreen(state: RobotDetailState, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Back",
                    tint = OazisColors.TextPrimary,
                )
            }
            AppHeader(modifier = Modifier.weight(1f))
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            MapCard(fleet = state.fleet, selectedId = state.selected?.id)
            state.selected?.let { robot -> RobotInfoCard(robot) }
        }
    }
}

@Composable
private fun MapCard(fleet: List<Robot>, selectedId: String?) {
    OazisCard(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.9f)
                .clip(RoundedCornerShape(12.dp))
                .background(OazisColors.BackgroundBottom.copy(alpha = 0.6f)),
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cols = 6
                val rows = 6
                val cellW = size.width / cols
                val cellH = size.height / rows
                val gridColor = OazisColors.CardOutline.copy(alpha = 0.6f)
                val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f)

                for (i in 1 until cols) {
                    drawLine(
                        color = gridColor,
                        start = Offset(cellW * i, 0f),
                        end = Offset(cellW * i, size.height),
                        strokeWidth = 1f,
                        pathEffect = dash,
                    )
                }
                for (j in 1 until rows) {
                    drawLine(
                        color = gridColor,
                        start = Offset(0f, cellH * j),
                        end = Offset(size.width, cellH * j),
                        strokeWidth = 1f,
                        pathEffect = dash,
                    )
                }

                fleet.forEach { robot ->
                    val color = dotColor(robot.status)
                    val center = Offset(size.width * robot.mapX, size.height * robot.mapY)
                    val isSelected = robot.id == selectedId
                    if (isSelected) {
                        drawCircle(color = color.copy(alpha = 0.25f), radius = 24f, center = center)
                    }
                    drawCircle(color = color, radius = if (isSelected) 14f else 10f, center = center)
                }
            }
        }
    }
}

@Composable
private fun RobotInfoCard(robot: Robot) {
    OazisCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(OazisColors.NeonCyan.copy(alpha = 0.18f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.SmartToy,
                        contentDescription = null,
                        tint = OazisColors.NeonCyan,
                        modifier = Modifier.size(24.dp),
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        robot.name,
                        color = OazisColors.TextPrimary,
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        robot.code,
                        color = OazisColors.TextSecondary,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                StatusChip(robot.status)
            }

            MetricBar(
                icon = Icons.Outlined.BatteryStd,
                label = "Battery",
                value = robot.battery,
                color = batteryColor(robot.battery),
            )
            MetricBar(
                icon = Icons.Filled.Favorite,
                label = "Health",
                value = robot.health,
                color = healthColor(robot.health),
            )
        }
    }
}

@Composable
private fun StatusChip(status: RobotStatus) {
    val color = statusColor(status)
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(color.copy(alpha = 0.15f))
            .padding(horizontal = 12.dp, vertical = 6.dp),
    ) {
        Text(status.name, color = color, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
private fun MetricBar(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: Float,
    color: Color,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(8.dp))
            Text(label, color = OazisColors.TextPrimary, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.weight(1f))
            Text("${(value * 100).toInt()}%", color = color, style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(8.dp))
        NeonProgressBar(progress = value, color = color)
    }
}

private fun dotColor(status: RobotStatus): Color = when (status) {
    RobotStatus.Active -> OazisColors.NeonCyan
    RobotStatus.Scanning -> OazisColors.NeonCyan
    RobotStatus.Idle -> OazisColors.NeonMint
    RobotStatus.Charging -> OazisColors.NeonMint
    RobotStatus.Maintenance -> OazisColors.NeonAmber
    RobotStatus.CriticalError -> OazisColors.NeonRed
}
