package com.lyannyi.aspsr.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lyannyi.aspsr.dao.NoteDao
import com.lyannyi.aspsr.data.App
import com.lyannyi.aspsr.entity.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class NotesViewModel : ViewModel() {
    val db = App.instance?.database

    val noteDao: NoteDao? = db?.noteDao()

    var notes = mutableStateOf<List<Note>>(emptyList())

    fun loadNotes() {
        viewModelScope.launch(Dispatchers.IO) {
            val loadedProjects = noteDao?.getNotes() ?: emptyList()
            withContext(Dispatchers.Main) {
                notes.value = loadedProjects
            }
        }
    }

    fun updateNote(note: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            noteDao?.updateNote(note)
            loadNotes()
        }
    }

    fun addNote(note: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            noteDao?.insertNote(note)
            loadNotes()
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            noteDao?.deleteNote(note)
            loadNotes()
        }
    }
}