package tm.oazis.app.ui.screen.robots

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import tm.oazis.app.data.repository.OazisRepository

class RobotsListViewModel(
    private val repository: OazisRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(RobotsListState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                repository.fleetHealth(),
                repository.currentTask(),
                repository.robots(),
            ) { health, task, robots ->
                RobotsListState(
                    isLoading = false,
                    fleetHealth = health,
                    currentTask = task,
                    robots = robots,
                )
            }.collect { newState -> _state.update { newState } }
        }
    }
}
