package tm.oazis.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import tm.oazis.app.ui.screen.login.LoginRoute
import tm.oazis.app.ui.screen.main.MainScaffold
import tm.oazis.app.ui.screen.robotdetail.RobotDetailRoute

@Composable
fun AppNavHost() {
    val rootNav = rememberNavController()
    NavHost(
        navController = rootNav,
        startDestination = Route.Login,
    ) {
        composable<Route.Login> {
            LoginRoute(
                onLoggedIn = {
                    rootNav.navigate(Route.Main) {
                        popUpTo(Route.Login) { inclusive = true }
                    }
                },
            )
        }
        composable<Route.Main> {
            MainScaffold(
                onOpenRobot = { robotId ->
                    rootNav.navigate(Route.RobotDetail(robotId))
                },
            )
        }
        composable<Route.RobotDetail> { entry ->
            val args = entry.toRoute<Route.RobotDetail>()
            RobotDetailRoute(
                robotId = args.robotId,
                onBack = { rootNav.popBackStack() },
            )
        }
    }
}
