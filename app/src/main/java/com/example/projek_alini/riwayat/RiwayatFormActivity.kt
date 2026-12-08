package com.example.projek_alini.riwayat

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import com.example.projek_alini.R
import com.example.projek_alini.data.api.RetrofitClient
import com.example.projek_alini.databinding.ActivityRiwayatFormBinding
import kotlinx.coroutines.launch

class RiwayatFormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityRiwayatFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.toolbar.updatePadding(top = bars.top)
            v.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
            insets
        }

        val isEdit = intent.hasExtra("id")
        val riwayatId = intent.getLongExtra("id", 0)

        binding.toolbar.title = if (isEdit) "Edit Riwayat" else "Tambah Riwayat"
        binding.toolbar.setNavigationIcon(R.drawable.ic_arrow_back)
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.btnSaveRiwayat.text = if (isEdit) "Update" else "Simpan"

        // Kondisi terisi otomatis bila dibuka dari halaman Detail
        intent.getStringExtra("kondisi")?.let { binding.etKondisi.setText(it) }

        if (isEdit) {
            binding.etKondisi.setText(intent.getStringExtra("kondisi"))
            binding.etTindakan.setText(intent.getStringExtra("tindakan"))
            binding.etKeterangan.setText(intent.getStringExtra("keterangan"))
        }

        binding.btnSaveRiwayat.setOnClickListener {
            val kondisi = binding.etKondisi.text.toString().trim()
            val tindakan = binding.etTindakan.text.toString().trim()
            val keterangan = binding.etKeterangan.text.toString().trim()

            if (kondisi.isBlank() || tindakan.isBlank() || keterangan.isBlank()) {
                Toast.makeText(this, "Isi semua kolom", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val data = mapOf(
                "kondisi" to kondisi,
                "tindakan" to tindakan,
                "keterangan" to keterangan
            )
            binding.btnSaveRiwayat.isEnabled = false

            lifecycleScope.launch {
                try {
                    val api = RetrofitClient.riwayatService
                    val response = if (isEdit) {
                        api.editRiwayat(RetrofitClient.API_KEY, "eq.$riwayatId", data)
                    } else {
                        api.addRiwayat(RetrofitClient.API_KEY, data)
                    }

                    if (response.isSuccessful) {
                        finish()
                    } else {
                        Toast.makeText(this@RiwayatFormActivity,
                            "Gagal: ${response.code()}", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@RiwayatFormActivity,
                        "Koneksi gagal", Toast.LENGTH_SHORT).show()
                }
                binding.btnSaveRiwayat.isEnabled = true
            }
        }
    }
}
