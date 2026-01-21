package com.prepify.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prepify.model.User
import com.prepify.model.UserRole
import com.prepify.repository.AdminRepository
import com.prepify.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AdminPanelViewModel @Inject constructor(
    private val adminRepository: AdminRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _allUsers = MutableStateFlow<List<User>>(emptyList())
    val allUsers: StateFlow<List<User>> = _allUsers

    private val _activeUsers = MutableStateFlow<List<User>>(emptyList())
    val activeUsers: StateFlow<List<User>> = _activeUsers

    private val _uiState = MutableStateFlow<UIState>(UIState.Idle)
    val uiState: StateFlow<UIState> = _uiState

    private val _selectedUserData = MutableStateFlow<Map<String, Any?>>(emptyMap())
    val selectedUserData: StateFlow<Map<String, Any?>> = _selectedUserData

    fun loadAllUsers() {
        viewModelScope.launch {
            try {
                _uiState.value = UIState.Loading
                val users = userRepository.getAllUsers()
                _allUsers.value = users
                _uiState.value = UIState.Success
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to load users")
            }
        }
    }

    fun loadActiveUsers() {
        viewModelScope.launch {
            try {
                val active = userRepository.getActiveUsers()
                _activeUsers.value = active
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to load active users")
            }
        }
    }

    fun banUser(userId: String) {
        viewModelScope.launch {
            try {
                userRepository.banUser(userId)
                loadAllUsers()
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to ban user")
            }
        }
    }

    fun unbanUser(userId: String) {
        viewModelScope.launch {
            try {
                userRepository.unbanUser(userId)
                loadAllUsers()
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to unban user")
            }
        }
    }

    fun promoteToAdmin(userId: String) {
        viewModelScope.launch {
            try {
                val user = userRepository.getUserById(userId)
                if (user != null) {
                    val updatedUser = user.copy(role = UserRole.ADMIN)
                    userRepository.createUser(updatedUser)
                    loadAllUsers()
                }
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to promote user")
            }
        }
    }

    fun demoteAdmin(userId: String) {
        viewModelScope.launch {
            try {
                val user = userRepository.getUserById(userId)
                if (user != null) {
                    val updatedUser = user.copy(role = UserRole.STUDENT)
                    userRepository.createUser(updatedUser)
                    loadAllUsers()
                }
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to demote admin")
            }
        }
    }

    fun viewUserStudyData(userId: String) {
        viewModelScope.launch {
            try {
                val data = adminRepository.getUserStudyData(userId)
                _selectedUserData.value = data
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to load user data")
            }
        }
    }

    fun viewUserActivities(userId: String) {
        viewModelScope.launch {
            try {
                val activities = adminRepository.getUserActivities(userId)
                _selectedUserData.value = mapOf("activities" to activities)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to load user activities")
            }
        }
    }
}
