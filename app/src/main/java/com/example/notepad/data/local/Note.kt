package com.example.notepad.data.local

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "notes_table")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isPinned: Boolean = false,
    val tags: String = "", // Comma separated tags
    val isLocked: Boolean = false,
    val password: String? = null,
    val color: Int = 0xFFFFFFFF.toInt() // Default white
) : Parcelable
