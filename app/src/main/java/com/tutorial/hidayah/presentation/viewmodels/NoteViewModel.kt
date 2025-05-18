package com.tutorial.hidayah.presentation.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tutorial.hidayah.data.local.NoteEntity
import com.tutorial.hidayah.domain.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteViewModel @Inject constructor(
    private val repository: NoteRepository
): ViewModel() {



    val getAllNotes: Flow<List<NoteEntity>> = repository.getAllNotes()

    fun addNote(noteEntity: NoteEntity) {
        viewModelScope.launch {
            repository.insert(noteEntity)
        }
    }

    fun deleteNote(noteEntity: NoteEntity) {
        viewModelScope.launch {
            delay(100)
            repository.delete(noteEntity)
            _noteDeleted.value = true
        }
    }

    fun updateNote(noteEntity: NoteEntity){
        viewModelScope.launch {
            repository.update(noteEntity)
        }
    }

    fun getNoteById(id: Long): Flow<NoteEntity> {
        return repository.getNoteById(id)
    }

    private val _noteDeleted = mutableStateOf(false)
    val noteDeleted: State<Boolean> = _noteDeleted
    fun resetDeletionState() {
        _noteDeleted.value = false
    }

    private val _noteTitle = mutableStateOf("")

    val noteTitle: State<String> = _noteTitle
    fun onNoteTitleChange(title: String) {
        _noteTitle.value = title
    }
    private val _characters = mutableStateOf(0)

    val characters = _characters
    fun onCharactersChange(char: Int) {
        _characters.value = char
    }

    private val _noteDescription = mutableStateOf("")
    val noteDescription = _noteDescription
    fun onNoteDescriptionChange(content: String) {
        _noteDescription.value = content
    }

    private val _searchText = MutableStateFlow("")
    val searchText = _searchText.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching = _isSearching.asStateFlow()

    private val _notes = MutableStateFlow<List<NoteEntity>>(emptyList())
    val notes = _searchText.combine(_notes) { text, notes ->
        if (text.isBlank()) {
            notes
        } else {
            notes.filter {
                it.doesMatchSearchQuery(text)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), _notes.value)

    init {
        // Collect getAllNotes and assign it to _notes
        viewModelScope.launch {
            getAllNotes.collect { notes ->
                _notes.value = notes
            }
        }
    }

    fun onSearchTextChange(text: String) {
        _searchText.value = text
    }
}

