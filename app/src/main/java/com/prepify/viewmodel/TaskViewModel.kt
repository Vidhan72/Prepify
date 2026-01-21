package com.prepify.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prepify.model.Task
import com.prepify.model.TaskPriority
import com.prepify.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val taskRepository: TaskRepository
) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    private val _uiState = MutableStateFlow<UIState>(UIState.Idle)
    val uiState: StateFlow<UIState> = _uiState

    fun loadUserTasks(userId: String) {
        viewModelScope.launch {
            try {
                _uiState.value = UIState.Loading
                val userTasks = taskRepository.getUserTasks(userId)
                _tasks.value = userTasks.sortedBy { it.dueDate }
                _uiState.value = UIState.Success
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to load tasks")
            }
        }
    }

    fun addTask(userId: String, title: String, description: String, dueDate: Long, priority: TaskPriority) {
        viewModelScope.launch {
            try {
                val task = Task(
                    taskId = UUID.randomUUID().toString(),
                    userId = userId,
                    title = title,
                    description = description,
                    dueDate = dueDate,
                    priority = priority
                )
                taskRepository.addTask(task)
                loadUserTasks(userId)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to add task")
            }
        }
    }

    fun completeTask(userId: String, taskId: String) {
        viewModelScope.launch {
            try {
                taskRepository.completeTask(taskId)
                loadUserTasks(userId)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to complete task")
            }
        }
    }

    fun deleteTask(userId: String, taskId: String) {
        viewModelScope.launch {
            try {
                taskRepository.deleteTask(taskId)
                loadUserTasks(userId)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to delete task")
            }
        }
    }

    fun getPendingTasks(): List<Task> {
        return _tasks.value.filter { !it.isCompleted }
    }

    fun getCompletedTasks(): List<Task> {
        return _tasks.value.filter { it.isCompleted }
    }
}
