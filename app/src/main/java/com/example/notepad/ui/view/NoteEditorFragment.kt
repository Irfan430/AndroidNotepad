package com.example.notepad.ui.view

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.notepad.NotepadApplication
import com.example.notepad.R
import com.example.notepad.data.local.Note
import com.example.notepad.databinding.FragmentNoteEditorBinding
import com.example.notepad.ui.viewmodel.NoteViewModel
import com.example.notepad.ui.viewmodel.NoteViewModelFactory
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class NoteEditorFragment : Fragment() {

    private var _binding: FragmentNoteEditorBinding? = null
    private val binding get() = _binding!!

    private val args: NoteEditorFragmentArgs by navArgs()
    private val noteViewModel: NoteViewModel by viewModels {
        NoteViewModelFactory((requireActivity().application as NotepadApplication).repository)
    }

    private var currentNote: Note? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNoteEditorBinding.inflate(inflater, container, false)
        setHasOptionsMenu(true)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupEditor()

        if (args.noteId != -1) {
            noteViewModel.getNoteById(args.noteId).observe(viewLifecycleOwner) { note ->
                note?.let {
                    currentNote = it
                    binding.etTitle.setText(it.title)
                    binding.editor.html = it.content
                }
            }
        }
    }

    private fun setupEditor() {
        binding.editor.setPlaceholder("Start typing...")
        binding.editor.setPadding(10, 10, 10, 10)
        
        binding.actionBold.setOnClickListener { binding.editor.setBold() }
        binding.actionItalic.setOnClickListener { binding.editor.setItalic() }
        binding.actionUnderline.setOnClickListener { binding.editor.setUnderline() }
        binding.actionBullet.setOnClickListener { binding.editor.setBullets() }

        binding.editor.setOnTextChangeListener { text ->
            val wordCount = text.trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }.size
            binding.tvWordCount.text = "Words: $wordCount"
        }
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_note_editor, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_save -> {
                saveNote()
                true
            }
            R.id.action_delete -> {
                deleteNote()
                true
            }
            R.id.action_pin -> {
                togglePin()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun saveNote() {
        val title = binding.etTitle.text.toString()
        val content = binding.editor.html ?: ""

        if (title.isEmpty() && content.isEmpty()) {
            Toast.makeText(requireContext(), "Note is empty", Toast.LENGTH_SHORT).show()
            return
        }

        val note = currentNote?.copy(
            title = title,
            content = content,
            timestamp = System.currentTimeMillis()
        ) ?: Note(
            title = title,
            content = content
        )

        if (currentNote == null) {
            noteViewModel.insert(note)
        } else {
            noteViewModel.update(note)
        }

        Toast.makeText(requireContext(), "Note saved", Toast.LENGTH_SHORT).show()
        findNavController().navigateUp()
    }

    private fun deleteNote() {
        currentNote?.let {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Delete Note")
                .setMessage("Are you sure you want to delete this note?")
                .setPositiveButton("Delete") { _, _ ->
                    noteViewModel.delete(it)
                    findNavController().navigateUp()
                }
                .setNegativeButton("Cancel", null)
                .show()
        } ?: findNavController().navigateUp()
    }

    private fun togglePin() {
        currentNote?.let {
            val updatedNote = it.copy(isPinned = !it.isPinned)
            noteViewModel.update(updatedNote)
            currentNote = updatedNote
            Toast.makeText(requireContext(), if (updatedNote.isPinned) "Pinned" else "Unpinned", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
