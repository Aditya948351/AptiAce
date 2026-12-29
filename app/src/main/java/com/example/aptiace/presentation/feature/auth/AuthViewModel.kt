package com.example.aptiace.presentation.feature.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aptiace.domain.usecase.auth.LoginAsGuestUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false
)

sealed class AuthEvent {
    object NavigateToHome : AuthEvent()
    data class ShowError(val message: String) : AuthEvent()
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginAsGuestUseCase: LoginAsGuestUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthState())
    val uiState: StateFlow<AuthState> = _uiState.asStateFlow()

    private val _eventFlow = MutableSharedFlow<AuthEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    fun loginAsGuest() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val result = loginAsGuestUseCase()
            _uiState.update { it.copy(isLoading = false) }
            
            result.fold(
                onSuccess = {
                    _uiState.update { it.copy(isAuthenticated = true) }
                    _eventFlow.emit(AuthEvent.NavigateToHome)
                },
                onFailure = { error ->
                    _eventFlow.emit(AuthEvent.ShowError(error.message ?: "Login failed"))
                }
            )
        }
    }
}
