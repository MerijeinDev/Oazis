package tm.oazis.app.ui.screen.robotdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import tm.oazis.app.data.repository.OazisRepository

class RobotDetailViewModel(
    private val repository: OazisRepository,
    private val robotId: String,
) : ViewModel() {

    private val _state = MutableStateFlow(RobotDetailState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            combine(repository.robot(robotId), repository.robots()) { robot, fleet ->
                RobotDetailState(isLoading = false, selected = robot, fleet = fleet)
            }.collect { newState -> _state.update { newState } }
        }
    }
}
