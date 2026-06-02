package tm.oazis.app.ui.screen.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import tm.oazis.app.data.repository.OazisRepository

class LoginViewModel(
    private val repository: OazisRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    private val _events = Channel<LoginEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun onAction(action: LoginAction) {
        when (action) {
            is LoginAction.UsernameChanged ->
                _state.update { it.copy(username = action.value, error = null) }
            is LoginAction.PasswordChanged ->
                _state.update { it.copy(password = action.value, error = null) }
            LoginAction.Submit -> submit()
        }
    }

    private fun submit() {
        val current = _state.value
        if (current.isSubmitting) return
        if (current.username.isBlank() || current.password.isBlank()) {
            _state.update { it.copy(error = "Enter username and password") }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(isSubmitting = true, error = null) }
            delay(400)
            val ok = repository.login(current.username, current.password)
            if (ok) {
                _state.update { it.copy(isSubmitting = false) }
                _events.send(LoginEvent.LoggedIn)
            } else {
                _state.update {
                    it.copy(isSubmitting = false, error = "Invalid credentials")
                }
            }
        }
    }
}
