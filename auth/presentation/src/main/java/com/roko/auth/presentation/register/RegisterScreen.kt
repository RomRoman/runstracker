package com.roko.auth.presentation.register

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roko.auth.domain.PasswordValidationState
import com.roko.auth.domain.UserDataValidator
import com.roko.auth.presentation.R
import com.roko.core.presentation.designsystem.CheckIcon
import com.roko.core.presentation.designsystem.CrossIcon
import com.roko.core.presentation.designsystem.EmailIcon
import com.roko.core.presentation.designsystem.Poppins
import com.roko.core.presentation.designsystem.RunsTrackerTheme
import com.roko.core.presentation.designsystem.RunstrackerDarkRed
import com.roko.core.presentation.designsystem.RunstrackerGray
import com.roko.core.presentation.designsystem.RunstrackerGreen
import com.roko.core.presentation.designsystem.components.GradientBackground
import com.roko.core.presentation.designsystem.components.RunstrackerActionButton
import com.roko.core.presentation.designsystem.components.RunstrackerPasswordTextField
import com.roko.core.presentation.designsystem.components.RunstrackerScaffold
import com.roko.core.presentation.designsystem.components.RunstrackerTextField
import com.roko.core.presentation.ui.ObserveAsEvents
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun RegisterScreenRoot(
    onSignInClick: () -> Unit,
    onSuccessfulRegistration: () -> Unit,
    viewModel: RegisterViewModel = koinViewModel()
) {
    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current
    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is RegisterEvent.Error -> {
                keyboardController?.hide()
                Toast.makeText(
                    context,
                    event.message.asString(context),
                    Toast.LENGTH_LONG
                ).show()
            }

            RegisterEvent.RegistrationSuccess -> {
                keyboardController?.hide()
                Toast.makeText(
                    context,
                    R.string.registration_successful,
                    Toast.LENGTH_LONG
                ).show()
                onSuccessfulRegistration()
            }
        }
    }

    RegisterScreen(
        state = viewModel.state,
        onAction = { action ->
            when (action) {
                RegisterAction.OnLoginClick -> onSignInClick()
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
private fun RegisterScreen(
    state: RegisterState,
    onAction: (RegisterAction) -> Unit
) {

    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    val keyboardHeight = WindowInsets.ime.getBottom(LocalDensity.current)

    LaunchedEffect(key1 = keyboardHeight) {
        coroutineScope.launch {
            scrollState.scrollBy(keyboardHeight.toFloat())
        }
    }

    RunstrackerScaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .padding(vertical = 16.dp)
                .padding(top = 16.dp)
                .imePadding(),
        ) {
            val focusManager = LocalFocusManager.current

            Column(
                modifier = Modifier
                    .verticalScroll(scrollState)
                    .align(Alignment.TopCenter)
            ) {
                Text(
                    text = stringResource(R.string.create_account),
                    style = MaterialTheme.typography.headlineMedium
                )
                val annotatedString = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            fontFamily = Poppins,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    ) {
                        append(stringResource(R.string.already_have_an_account) + " ")
                    }
                    withLink(
                        LinkAnnotation.Clickable(
                            tag = "click_login",
                            styles = TextLinkStyles(
                                style = SpanStyle(
                                    fontFamily = Poppins,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            ),
                            linkInteractionListener = {
                                onAction(RegisterAction.OnLoginClick)
                            }
                        )
                    ) {
                        append(stringResource(R.string.login))
                    }
                }
                Text(
                    text = annotatedString,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(48.dp))
                RunstrackerTextField(
                    state = state.email,
                    startIcon = EmailIcon,
                    endIcon = if (state.isEmailValid) CheckIcon else null,
                    hint = stringResource(R.string.email_hint),
                    title = stringResource(R.string.email),
                    additionalInfo = stringResource(R.string.email_description),
                    modifier = Modifier.fillMaxWidth(),
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                )
                Spacer(modifier = Modifier.height(16.dp))
                RunstrackerPasswordTextField(
                    state = state.password,
                    hint = stringResource(R.string.password),
                    title = stringResource(R.string.password),
                    isPasswordVisible = state.isPasswordVisible,
                    onTogglePasswordVisibility = {
                        onAction(RegisterAction.OnTogglePasswordVisibilityClick)
                    },
                    keyboardAction = {
                        focusManager.clearFocus()
                        if (state.canRegister) {
                            onAction(RegisterAction.OnRegisterClick)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(modifier = Modifier.height(16.dp))
                PasswordRequirement(
                    text = stringResource(
                        R.string.at_least_x_characters,
                        UserDataValidator.MIN_PASSWORD_LENGTH
                    ),
                    isValid = state.passwordValidationState.hasMinLength
                )
                Spacer(modifier = Modifier.height(4.dp))
                PasswordRequirement(
                    text = stringResource(
                        R.string.at_least_one_number
                    ),
                    isValid = state.passwordValidationState.hasNumber
                )
                Spacer(modifier = Modifier.height(4.dp))
                PasswordRequirement(
                    text = stringResource(
                        R.string.contains_lowercase_character
                    ),
                    isValid = state.passwordValidationState.hasLowerCaseCharacter
                )
                Spacer(modifier = Modifier.height(4.dp))
                PasswordRequirement(
                    text = stringResource(
                        R.string.contains_uppercase_character
                    ),
                    isValid = state.passwordValidationState.hasUpperCaseCharacter
                )
                Spacer(modifier = Modifier.height(80.dp))
            }

            RunstrackerActionButton(
                text = stringResource(R.string.register),
                isLoading = state.isRegistering,
                enabled = state.canRegister,
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter),
                onClick = {
                    focusManager.clearFocus()
                    onAction(RegisterAction.OnRegisterClick)
                }
            )

        }
    }
}

@Composable
fun PasswordRequirement(
    text: String,
    isValid: Boolean = false,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (isValid) CheckIcon else CrossIcon,
            contentDescription = null,
            tint = if (isValid) RunstrackerGreen else RunstrackerDarkRed
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 14.sp
        )
    }
}

@Preview
@Composable
private fun RegisterScreenPreview() {
    RunsTrackerTheme {
        RegisterScreen(
            state = RegisterState(
                isEmailValid = true,
                passwordValidationState = PasswordValidationState(
                    hasLowerCaseCharacter = true,
                    hasUpperCaseCharacter = true,
                    hasNumber = true,
                    hasMinLength = true
                )
            ),
            onAction = {}
        )
    }
}