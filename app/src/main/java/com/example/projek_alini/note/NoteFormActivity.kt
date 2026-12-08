package com.example.projek_alini.note

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import com.example.projek_alini.R
import com.example.projek_alini.data.AppDatabase
import com.example.projek_alini.data.entity.NoteEntity
import com.example.projek_alini.databinding.ActivityNoteFormBinding
import kotlinx.coroutines.launch

class NoteFormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityNoteFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.toolbar.updatePadding(top = bars.top)
            v.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
            insets
        }

        val isEdit = intent.hasExtra("id")
        val noteId = intent.getIntExtra("id", 0)

        binding.toolbar.title = if (isEdit) "Edit Catatan" else "Tambah Catatan"
        binding.toolbar.setNavigationIcon(R.drawable.ic_arrow_back)
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.btnSaveNote.text = if (isEdit) "Update" else "Simpan"

        if (isEdit) {
            binding.etTitle.setText(intent.getStringExtra("title"))
            binding.etContent.setText(intent.getStringExtra("content"))
        }

        binding.btnSaveNote.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val content = binding.etContent.text.toString().trim()

            if (title.isBlank() || content.isBlank()) {
                Toast.makeText(this, "Isi judul dan catatan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.btnSaveNote.isEnabled = false

            lifecycleScope.launch {
                val dao = AppDatabase.getInstance(this@NoteFormActivity).noteDao()
                if (isEdit) {
                    dao.update(NoteEntity(id = noteId, title = title, content = content))
                } else {
                    dao.insert(NoteEntity(title = title, content = content))
                }
                finish()
            }
        }
    }
}
