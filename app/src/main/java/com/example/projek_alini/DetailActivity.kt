package com.example.projek_alini

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.projek_alini.riwayat.RiwayatFormActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvTitle = findViewById<TextView>(R.id.tvTitleDetail)
        val tvDesc = findViewById<TextView>(R.id.tvDescription)
        val tvSteps = findViewById<TextView>(R.id.tvFeatureList)
        val tvBadge = findViewById<TextView>(R.id.tvCategoryBadge)
        val btnBack = findViewById<Button>(R.id.btnBack)
        val btnCatat = findViewById<Button>(R.id.btnCatat)
        val btnPanduan = findViewById<Button>(R.id.btnPanduan)

        val titleExtra = intent.getStringExtra("EXTRA_TITLE") ?: "Pertolongan Pertama"
        tvTitle.text = titleExtra

        // Data diambil dari satu sumber yang sama dengan Beranda dan Cari
        val kondisi = KondisiData.cari(titleExtra)
        if (kondisi != null) {
            findViewById<ImageView>(R.id.imgDetailHeader).setImageResource(kondisi.ikon)
            tvBadge.text = kondisi.kategori
            tvDesc.text = kondisi.deskripsi
            tvSteps.text = kondisi.daftarLangkah
                .mapIndexed { i, langkah -> "${i + 1}. $langkah" }
                .joinToString("\n")
        }

        // Membuka panduan langkah demi langkah
        btnPanduan.setOnClickListener {
            val intent = Intent(this, PanduanActivity::class.java)
            intent.putExtra("EXTRA_TITLE", titleExtra)
            startActivity(intent)
        }

        // Membuka form Riwayat dengan kondisi sudah terisi
        btnCatat.setOnClickListener {
            val intent = Intent(this, RiwayatFormActivity::class.java)
            intent.putExtra("kondisi", titleExtra)
            startActivity(intent)
        }

        btnBack.setOnClickListener { finish() }
    }
}
