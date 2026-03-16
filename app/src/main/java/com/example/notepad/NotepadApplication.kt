package com.example.notepad

import android.app.Application
import com.example.notepad.data.local.NoteDatabase
import com.example.notepad.data.repository.NoteRepository

class NotepadApplication : Application() {
    val database by lazy { NoteDatabase.getDatabase(this) }
    val repository by lazy { NoteRepository(database.noteDao()) }
}
