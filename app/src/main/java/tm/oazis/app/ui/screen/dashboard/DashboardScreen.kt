package tm.oazis.app.ui.screen.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.outlined.DeviceThermostat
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
import tm.oazis.app.data.model.ModuleStatus
import tm.oazis.app.data.model.StationModule
import tm.oazis.app.data.model.StationOverview
import tm.oazis.app.ui.component.AppHeader
import tm.oazis.app.ui.component.NeonProgressBar
import tm.oazis.app.ui.component.OazisCard
import tm.oazis.app.ui.component.StatPill
import tm.oazis.app.ui.theme.OazisColors

@Composable
fun DashboardRoute(viewModel: DashboardViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    DashboardScreen(state)
}

@Composable
private fun DashboardScreen(state: DashboardState) {
    Column(modifier = Modifier.fillMaxSize()) {
        AppHeader()
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            items(state.modules, key = { it.id }) { module -> ModuleCard(module) }
            state.overview?.let { overview ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    StationOverviewCard(overview)
                }
                item(span = { GridItemSpan(maxLineSpan) }) {
                    StationSummaryCard(overview.summaryHeadline)
                }
            }
            item(span = { GridItemSpan(maxLineSpan) }) { Spacer(Modifier.height(8.dp)) }
        }
    }
}

@Composable
private fun ModuleCard(module: StationModule) {
    OazisCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(OazisColors.SurfaceElevated),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = module.name.first().toString(),
                        color = OazisColors.NeonCyan,
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                Spacer(Modifier.weight(1f))
                Box(
                    Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(statusColor(module.status)),
                )
            }
            Text(module.name, color = OazisColors.TextPrimary, style = MaterialTheme.typography.titleMedium)
            Text(module.subtitle, color = statusColor(module.status), style = MaterialTheme.typography.bodySmall)

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StatPill(
                    icon = Icons.Outlined.DeviceThermostat,
                    label = "${module.temperatureC}°C",
                    color = OazisColors.NeonAmber,
                )
                StatPill(
                    icon = Icons.Filled.Bolt,
                    label = "${module.targetTemperatureC}°C",
                    color = OazisColors.NeonMint,
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("Progress", color = OazisColors.TextSecondary, style = MaterialTheme.typography.labelSmall)
                    Text(
                        "${(module.progress * 100).toInt()}%",
                        color = progressColor(module.progress),
                        style = MaterialTheme.typography.labelSmall,
                    )
                }
                NeonProgressBar(progress = module.progress, color = progressColor(module.progress))
            }
        }
    }
}

@Composable
private fun StationOverviewCard(overview: StationOverview) {
    OazisCard(modifier = Modifier.fillMaxWidth()) {
        Column {
            Text(
                "Station Overview",
                color = OazisColors.NeonCyan,
                style = MaterialTheme.typography.titleMedium,
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                OverviewMetric(
                    label = "Modules",
                    value = "${overview.modulesOnline}/${overview.modulesTotal}",
                    valueColor = OazisColors.NeonMint,
                )
                OverviewMetric(
                    label = "Avg temperature",
                    value = "${overview.avgTemperatureC} °C",
                    valueColor = OazisColors.NeonRed,
                )
                OverviewMetric(
                    label = "Power",
                    value = "${overview.powerPercent}%",
                    valueColor = OazisColors.NeonAmber,
                )
            }
        }
    }
}

@Composable
private fun OverviewMetric(label: String, value: String, valueColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, color = OazisColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(4.dp))
        Text(value, color = valueColor, style = MaterialTheme.typography.titleLarge)
    }
}

@Composable
private fun StationSummaryCard(summary: String) {
    OazisCard(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Station Overview",
                    color = OazisColors.NeonCyan,
                    style = MaterialTheme.typography.titleMedium,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    summary,
                    color = OazisColors.NeonCyan,
                    style = MaterialTheme.typography.headlineSmall,
                )
            }
            Spacer(Modifier.width(12.dp))
            Box(
                Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(OazisColors.NeonCyan),
            )
        }
    }
}

private fun statusColor(status: ModuleStatus): Color = when (status) {
    ModuleStatus.Active -> OazisColors.NeonMint
    ModuleStatus.Warning -> OazisColors.NeonAmber
    ModuleStatus.CriticalError -> OazisColors.NeonRed
}

private fun progressColor(progress: Float): Color = when {
    progress >= 0.5f -> OazisColors.NeonMint
    progress >= 0.2f -> OazisColors.NeonAmber
    else -> OazisColors.NeonCyan
}
