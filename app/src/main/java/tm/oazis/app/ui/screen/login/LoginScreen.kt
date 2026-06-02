package tm.oazis.app.ui.screen.login

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import tm.oazis.app.R
import tm.oazis.app.ui.theme.OazisColors

@Composable
fun LoginRoute(
    onLoggedIn: () -> Unit,
    viewModel: LoginViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                LoginEvent.LoggedIn -> onLoggedIn()
            }
        }
    }

    LoginScreen(state = state, onAction = viewModel::onAction)
}

@Composable
private fun LoginScreen(
    state: LoginState,
    onAction: (LoginAction) -> Unit,
) {
    val focus = LocalFocusManager.current
    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = OazisColors.NeonCyan,
        unfocusedBorderColor = OazisColors.CardOutline,
        cursorColor = OazisColors.NeonCyan,
        focusedTextColor = OazisColors.TextPrimary,
        unfocusedTextColor = OazisColors.TextPrimary,
        focusedContainerColor = OazisColors.Surface,
        unfocusedContainerColor = OazisColors.Surface,
        focusedPlaceholderColor = OazisColors.TextMuted,
        unfocusedPlaceholderColor = OazisColors.TextMuted,
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .imePadding()
            .padding(horizontal = 28.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(40.dp))
        Text(
            text = "Oazis",
            style = MaterialTheme.typography.displaySmall,
            color = OazisColors.TextPrimary,
        )
        Spacer(Modifier.height(16.dp))
        Image(
            painter = painterResource(R.mipmap.ic_launcher_foreground),
            contentDescription = null,
            modifier = Modifier.size(120.dp),
        )
        Spacer(Modifier.weight(1f))

        OutlinedTextField(
            value = state.username,
            onValueChange = { onAction(LoginAction.UsernameChanged(it)) },
            placeholder = { Text("Admin") },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = textFieldColors,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = state.password,
            onValueChange = { onAction(LoginAction.PasswordChanged(it)) },
            placeholder = { Text("Password") },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            visualTransformation = PasswordVisualTransformation(),
            colors = textFieldColors,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(onDone = {
                focus.clearFocus()
                onAction(LoginAction.Submit)
            }),
            modifier = Modifier.fillMaxWidth(),
        )

        if (state.error != null) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = state.error,
                color = OazisColors.NeonRed,
                style = MaterialTheme.typography.bodySmall,
            )
        }

        Spacer(Modifier.weight(2f))

        OutlinedButton(
            onClick = {
                focus.clearFocus()
                onAction(LoginAction.Submit)
            },
            enabled = !state.isSubmitting,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, OazisColors.NeonMint),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = OazisColors.NeonMint,
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
        ) {
            Text(if (state.isSubmitting) "Signing in…" else "Log In")
        }

        Spacer(Modifier.height(24.dp))
    }
}
