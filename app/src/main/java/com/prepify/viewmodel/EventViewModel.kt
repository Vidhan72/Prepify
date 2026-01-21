package com.prepify.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prepify.model.StudyEvent
import com.prepify.repository.EventRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class EventViewModel @Inject constructor(
    private val eventRepository: EventRepository
) : ViewModel() {

    private val _events = MutableStateFlow<List<StudyEvent>>(emptyList())
    val events: StateFlow<List<StudyEvent>> = _events

    private val _upcomingEvents = MutableStateFlow<List<StudyEvent>>(emptyList())
    val upcomingEvents: StateFlow<List<StudyEvent>> = _upcomingEvents

    private val _uiState = MutableStateFlow<UIState>(UIState.Idle)
    val uiState: StateFlow<UIState> = _uiState

    fun loadUserEvents(userId: String) {
        viewModelScope.launch {
            try {
                _uiState.value = UIState.Loading
                val userEvents = eventRepository.getUserEvents(userId)
                _events.value = userEvents
                _uiState.value = UIState.Success
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to load events")
            }
        }
    }

    fun loadUpcomingEvents(userId: String) {
        viewModelScope.launch {
            try {
                val upcoming = eventRepository.getUpcomingEvents(userId, System.currentTimeMillis())
                _upcomingEvents.value = upcoming
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to load upcoming events")
            }
        }
    }

    fun addEvent(
        userId: String,
        title: String,
        description: String,
        startTime: Long,
        endTime: Long,
        subject: String,
        notificationMinutes: Int = 15
    ) {
        viewModelScope.launch {
            try {
                val event = StudyEvent(
                    eventId = UUID.randomUUID().toString(),
                    userId = userId,
                    title = title,
                    description = description,
                    startTime = startTime,
                    endTime = endTime,
                    subject = subject,
                    notificationMinutesBefore = notificationMinutes
                )
                eventRepository.addEvent(event)
                loadUserEvents(userId)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to add event")
            }
        }
    }

    fun deleteEvent(userId: String, eventId: String) {
        viewModelScope.launch {
            try {
                eventRepository.deleteEvent(eventId)
                loadUserEvents(userId)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to delete event")
            }
        }
    }
}
