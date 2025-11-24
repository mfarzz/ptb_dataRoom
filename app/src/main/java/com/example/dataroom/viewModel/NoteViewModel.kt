package com.example.dataroom.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dataroom.repository.NoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import com.example.dataroom.entity.Note
import kotlinx.coroutines.launch

class NoteViewModel(private val repo: NoteRepository) : ViewModel() {
    val notes : StateFlow<List<Note>> = repo.getAllNotes().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun insert(title: String, description: String) = viewModelScope.launch {
        if (title.isNotEmpty() && description.isNotEmpty())
            repo.insert(Note(title = title, description = description))
        else
            return@launch
    }

    fun update(id: Long, title: String, description: String) = viewModelScope.launch {
        if (id <= 0) return@launch
        repo.update(Note(id = id, title = title.trim(), description = description.trim()))
    }

    fun delete(note: Note) = viewModelScope.launch {
        repo.delete(note)
    }
}