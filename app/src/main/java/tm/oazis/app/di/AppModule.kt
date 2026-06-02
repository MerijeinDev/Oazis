package tm.oazis.app.di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import tm.oazis.app.data.repository.MockOazisRepository
import tm.oazis.app.data.repository.OazisRepository
import tm.oazis.app.ui.screen.dashboard.DashboardViewModel
import tm.oazis.app.ui.screen.login.LoginViewModel
import tm.oazis.app.ui.screen.robotdetail.RobotDetailViewModel
import tm.oazis.app.ui.screen.robots.RobotsListViewModel

val appModule = module {
    single<OazisRepository> { MockOazisRepository() }
    viewModel { LoginViewModel(get()) }
    viewModel { DashboardViewModel(get()) }
    viewModel { RobotsListViewModel(get()) }
    viewModel { (robotId: String) -> RobotDetailViewModel(get(), robotId) }
}
