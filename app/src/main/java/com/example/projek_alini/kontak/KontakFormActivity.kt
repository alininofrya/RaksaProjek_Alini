package com.example.projek_alini.kontak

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
import com.example.projek_alini.data.entity.EmergencyContact
import com.example.projek_alini.databinding.ActivityKontakFormBinding
import kotlinx.coroutines.launch

class KontakFormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityKontakFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.toolbar.updatePadding(top = bars.top)
            v.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
            insets
        }

        val isEdit = intent.hasExtra("id")
        val contactId = intent.getIntExtra("id", 0)

        binding.toolbar.title = if (isEdit) "Ubah Kontak" else "Tambah Kontak"
        binding.toolbar.setNavigationIcon(R.drawable.ic_arrow_back)
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.btnSaveKontak.text = if (isEdit) "Update" else "Simpan"

        if (isEdit) {
            binding.etNama.setText(intent.getStringExtra("name"))
            binding.etPhone.setText(intent.getStringExtra("phone"))
            binding.etHubungan.setText(intent.getStringExtra("relationship"))
        }

        binding.btnSaveKontak.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val phone = binding.etPhone.text.toString().replace(Regex("[\\s-]"), "")
            val hubungan = binding.etHubungan.text.toString().trim()

            if (nama.isBlank() || hubungan.isBlank()) {
                Toast.makeText(this, "Isi nama dan hubungan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            // Validasi nomor: boleh diawali +, panjang 8 sampai 15 digit
            if (!Regex("^\\+?[0-9]{8,15}$").matches(phone)) {
                binding.etPhone.error = "Nomor tidak valid (8-15 digit)"
                return@setOnClickListener
            }

            binding.btnSaveKontak.isEnabled = false

            lifecycleScope.launch {
                val dao = AppDatabase.getInstance(this@KontakFormActivity).contactDao()
                val contact = EmergencyContact(
                    id = if (isEdit) contactId else 0,
                    name = nama, phone = phone, relationship = hubungan
                )
                if (isEdit) dao.update(contact) else dao.insert(contact)
                finish()
            }
        }
    }
}
