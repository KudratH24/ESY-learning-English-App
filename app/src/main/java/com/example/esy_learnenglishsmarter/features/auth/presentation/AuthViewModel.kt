package com.example.esy_learnenglishsmarter.features.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface AuthEffect {
    object NavigateToHome : AuthEffect
}

@HiltViewModel
class AuthViewModel @Inject constructor() : ViewModel() {

    private val _effect = Channel<AuthEffect>()
    val effect = _effect.receiveAsFlow()

    fun onGoogleSignInClicked() {
        viewModelScope.launch {
            _effect.send(AuthEffect.NavigateToHome)
        }
    }

    fun onGuestSignInClicked() {
        viewModelScope.launch {
            _effect.send(AuthEffect.NavigateToHome)
        }
    }
}
