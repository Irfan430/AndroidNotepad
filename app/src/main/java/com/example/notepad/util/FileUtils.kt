package com.example.notepad.util

import android.content.Context
import android.os.Environment
import com.example.notepad.data.local.Note
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

object FileUtils {

    fun exportNoteToTxt(context: Context, note: Note): String? {
        val fileName = "${note.title.replace(" ", "_")}_${System.currentTimeMillis()}.txt"
        val content = "Title: ${note.title}\n\n${note.content.replace(Regex("<[^>]*>"), "")}"

        return try {
            val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
            val outputStream = FileOutputStream(file)
            outputStream.write(content.toByteArray())
            outputStream.close()
            file.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun backupDatabase(context: Context): String? {
        val dbFile = context.getDatabasePath("note_database")
        val backupFile = File(context.getExternalFilesDir(null), "note_database_backup")

        return try {
            dbFile.copyTo(backupFile, overwrite = true)
            backupFile.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun restoreDatabase(context: Context): Boolean {
        val dbFile = context.getDatabasePath("note_database")
        val backupFile = File(context.getExternalFilesDir(null), "note_database_backup")

        return if (backupFile.exists()) {
            try {
                backupFile.copyTo(dbFile, overwrite = true)
                true
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        } else {
            false
        }
    }
}
