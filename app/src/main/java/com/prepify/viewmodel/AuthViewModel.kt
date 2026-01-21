package com.prepify.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.prepify.model.User
import com.prepify.model.UserRole
import com.prepify.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val auth: FirebaseAuth,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    fun signUp(email: String, password: String, username: String) {
        viewModelScope.launch {
            try {
                _authState.value = AuthState.Loading
                val authResult = auth.createUserWithEmailAndPassword(email, password).result
                val userId = authResult?.user?.uid ?: throw Exception("Failed to create user")

                val user = User(
                    userId = userId,
                    email = email,
                    username = username,
                    role = UserRole.STUDENT,
                    isActive = true
                )

                userRepository.createUser(user)
                _currentUser.value = user
                _authState.value = AuthState.Success
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            try {
                _authState.value = AuthState.Loading
                val authResult = auth.signInWithEmailAndPassword(email, password).result
                val userId = authResult?.user?.uid ?: throw Exception("Failed to sign in")

                val user = userRepository.getUserById(userId) ?: throw Exception("User not found")
                
                if (user.isBanned) {
                    _authState.value = AuthState.Error("Your account has been banned")
                    return@launch
                }

                userRepository.updateUserStatus(userId, true)
                _currentUser.value = user
                _authState.value = AuthState.Success
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            try {
                _currentUser.value?.userId?.let {
                    userRepository.updateUserStatus(it, false)
                }
                auth.signOut()
                _currentUser.value = null
                _authState.value = AuthState.Idle
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun getCurrentUser() {
        viewModelScope.launch {
            try {
                val userId = auth.currentUser?.uid
                if (userId != null) {
                    val user = userRepository.getUserById(userId)
                    _currentUser.value = user
                } else {
                    _currentUser.value = null
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun isUserMasterAdmin(): Boolean {
        return _currentUser.value?.role?.name == "MASTER_ADMIN"
    }

    fun isUserAdmin(): Boolean {
        return _currentUser.value?.role?.name == "ADMIN" || isUserMasterAdmin()
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    data class Error(val message: String) : AuthState()
}
