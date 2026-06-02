package tm.oazis.app.ui.screen.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import tm.oazis.app.ui.navigation.Route
import tm.oazis.app.ui.screen.dashboard.DashboardRoute
import tm.oazis.app.ui.screen.robots.RobotsListRoute
import tm.oazis.app.ui.theme.OazisColors

private data class BottomItem(
    val route: Route,
    val label: String,
    val icon: ImageVector,
)

@Composable
fun MainScaffold(onOpenRobot: (String) -> Unit) {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val current = backStack?.destination

    val items = listOf(
        BottomItem(Route.Dashboard, "Dashboard", Icons.Outlined.GridView),
        BottomItem(Route.RobotsList, "Robots", Icons.Outlined.SmartToy),
    )

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            NavigationBar(containerColor = OazisColors.Surface, tonalElevation = 0.dp) {
                items.forEach { item ->
                    val routeName = item.route::class.qualifiedName
                    val selected = current?.hierarchy?.any {
                        it.route == routeName
                    } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = OazisColors.NeonCyan,
                            selectedTextColor = OazisColors.NeonCyan,
                            unselectedIconColor = OazisColors.TextMuted,
                            unselectedTextColor = OazisColors.TextMuted,
                            indicatorColor = OazisColors.SurfaceElevated,
                        ),
                    )
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Route.Dashboard,
            modifier = Modifier.padding(padding),
        ) {
            composable<Route.Dashboard> { DashboardRoute() }
            composable<Route.RobotsList> {
                RobotsListRoute(onOpenRobot = onOpenRobot)
            }
        }
    }
}
