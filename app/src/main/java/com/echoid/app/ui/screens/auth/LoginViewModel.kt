package com.echoid.app.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    fun login(email: String, password: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val result = authRepository.login(email, password)
            onResult(result.isSuccess)
        }
    }

    fun loginWithGoogle(idToken: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val result = authRepository.loginWithGoogle(idToken)
            onResult(result.isSuccess)
        }
    }

    fun loginWithGitHub(code: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val result = authRepository.loginWithGitHub(code)
            onResult(result.isSuccess)
        }
    }
}