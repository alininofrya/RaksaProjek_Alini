package com.example.projek_alini

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.example.projek_alini.databinding.ActivityPanduanBinding
import com.example.projek_alini.riwayat.RiwayatFormActivity

// Panduan pertolongan pertama yang ditampilkan satu langkah per layar
class PanduanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPanduanBinding
    private lateinit var kondisi: Kondisi
    private var langkahKe = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPanduanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.toolbar.updatePadding(top = bars.top)
            v.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
            insets
        }

        val judul = intent.getStringExtra("EXTRA_TITLE") ?: ""
        val data = KondisiData.cari(judul)
        if (data == null) {
            finish()
            return
        }
        kondisi = data
        langkahKe = savedInstanceState?.getInt("langkahKe") ?: 0

        binding.toolbar.title = "Panduan: ${kondisi.nama}"
        binding.toolbar.setNavigationIcon(R.drawable.ic_arrow_back)
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.tvPeringatan.text = "Perhatian: ${kondisi.peringatan}"

        binding.btnSebelumnya.setOnClickListener {
            if (langkahKe > 0) {
                langkahKe--
                tampilkanLangkah()
            }
        }
        binding.btnSelanjutnya.setOnClickListener {
            if (langkahKe < kondisi.langkah - 1) {
                langkahKe++
                tampilkanLangkah()
            } else {
                tanyaCatat()
            }
        }

        tampilkanLangkah()
    }

    private fun tampilkanLangkah() {
        val total = kondisi.langkah
        binding.tvProgresTeks.text = "Langkah ${langkahKe + 1} dari $total"
        binding.progressPanduan.setProgress((langkahKe + 1) * 100 / total, true)
        val langkah = kondisi.daftarLangkahGambar[langkahKe]
        binding.tvLangkah.text = langkah.teks
        binding.imgLangkah.setImageResource(langkah.gambar)
        binding.scrollPanduan.scrollTo(0, 0)
        binding.btnSebelumnya.isEnabled = langkahKe > 0
        binding.btnSelanjutnya.text = if (langkahKe == total - 1) "Selesai" else "Selanjutnya"
    }

    // Setelah langkah terakhir, pengguna dapat langsung mencatat pertolongan ke Riwayat
    private fun tanyaCatat() {
        AlertDialog.Builder(this)
            .setTitle("Panduan selesai")
            .setMessage("Simpan pertolongan ${kondisi.nama} ke Riwayat?")
            .setNegativeButton("Tidak") { _, _ -> finish() }
            .setPositiveButton("Simpan") { _, _ ->
                val intent = Intent(this, RiwayatFormActivity::class.java)
                intent.putExtra("kondisi", kondisi.nama)
                startActivity(intent)
                finish()
            }
            .show()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("langkahKe", langkahKe)
    }
}
