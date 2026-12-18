package com.example.projek_alini.profildarurat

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
import com.example.projek_alini.data.entity.EmergencyProfile
import com.example.projek_alini.databinding.ActivityProfilDaruratFormBinding
import kotlinx.coroutines.launch

class ProfilDaruratFormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityProfilDaruratFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.toolbar.updatePadding(top = bars.top)
            v.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
            insets
        }

        binding.toolbar.title = "Profil Darurat"
        binding.toolbar.setNavigationIcon(R.drawable.ic_arrow_back)
        binding.toolbar.setNavigationOnClickListener { finish() }

        val dao = AppDatabase.getInstance(this).profileDao()

        // Mengisi form dengan data tersimpan (mode ubah)
        lifecycleScope.launch {
            dao.get()?.let {
                binding.etNama.setText(it.fullName)
                binding.etGolongan.setText(it.bloodType)
                binding.etAlergi.setText(it.allergies)
                binding.etInfoMedis.setText(it.medicalInfo)
            }
        }

        binding.btnSaveProfil.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            if (nama.isBlank()) {
                binding.etNama.error = "Nama wajib diisi"
                return@setOnClickListener
            }

            binding.btnSaveProfil.isEnabled = false

            lifecycleScope.launch {
                dao.save(
                    EmergencyProfile(
                        fullName = nama,
                        bloodType = binding.etGolongan.text.toString().trim(),
                        allergies = binding.etAlergi.text.toString().trim(),
                        medicalInfo = binding.etInfoMedis.text.toString().trim()
                    )
                )
                Toast.makeText(this@ProfilDaruratFormActivity, "Profil tersimpan", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
