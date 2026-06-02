package tm.oazis.app.ui.screen.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import tm.oazis.app.data.repository.OazisRepository

class DashboardViewModel(
    private val repository: OazisRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(DashboardState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            combine(repository.modules(), repository.stationOverview()) { modules, overview ->
                DashboardState(isLoading = false, modules = modules, overview = overview)
            }.collect { newState -> _state.update { newState } }
        }
    }
}
