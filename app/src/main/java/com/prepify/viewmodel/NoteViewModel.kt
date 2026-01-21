package com.prepify.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prepify.model.Note
import com.prepify.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class NoteViewModel @Inject constructor(
    private val noteRepository: NoteRepository
) : ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes

    private val _uiState = MutableStateFlow<UIState>(UIState.Idle)
    val uiState: StateFlow<UIState> = _uiState

    fun loadUserNotes(userId: String) {
        viewModelScope.launch {
            try {
                _uiState.value = UIState.Loading
                val userNotes = noteRepository.getUserNotes(userId)
                _notes.value = userNotes
                _uiState.value = UIState.Success
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to load notes")
            }
        }
    }

    fun addNote(userId: String, title: String, content: String, subject: String) {
        viewModelScope.launch {
            try {
                val note = Note(
                    noteId = UUID.randomUUID().toString(),
                    userId = userId,
                    title = title,
                    content = content,
                    subject = subject
                )
                noteRepository.addNote(note)
                loadUserNotes(userId)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to add note")
            }
        }
    }

    fun deleteNote(userId: String, noteId: String) {
        viewModelScope.launch {
            try {
                noteRepository.deleteNote(noteId)
                loadUserNotes(userId)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to delete note")
            }
        }
    }

    fun pinNote(noteId: String, isPinned: Boolean, userId: String) {
        viewModelScope.launch {
            try {
                noteRepository.pinNote(noteId, isPinned)
                loadUserNotes(userId)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Failed to pin note")
            }
        }
    }
}

sealed class UIState {
    object Idle : UIState()
    object Loading : UIState()
    object Success : UIState()
    data class Error(val message: String) : UIState()
}
