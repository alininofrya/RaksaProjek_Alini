package com.example.projek_alini.informasi

import androidx.annotation.DrawableRes
import com.example.projek_alini.R

data class PerlengkapanModel(
    val name: String,
    val price: String,
    @DrawableRes val imageRes: Int
)

// Daftar perlengkapan P3K, dipakai oleh tab Perlengkapan dan tab Checklist
object PerlengkapanData {
    val list = listOf(
        PerlengkapanModel("Perban Elastis", "Rp 15.000", R.drawable.perlengkapan_perban_elastis),
        PerlengkapanModel("Kasa Steril", "Rp 8.000", R.drawable.perlengkapan_kasa_steril),
        PerlengkapanModel("Plester Luka", "Rp 10.000", R.drawable.perlengkapan_plester_luka),
        PerlengkapanModel("Cairan Antiseptik", "Rp 20.000", R.drawable.perlengkapan_cairan_antiseptik),
        PerlengkapanModel("Alkohol 70%", "Rp 12.000", R.drawable.perlengkapan_alkohol_70),
        PerlengkapanModel("Gunting Medis", "Rp 25.000", R.drawable.perlengkapan_gunting_medis),
        PerlengkapanModel("Pinset", "Rp 18.000", R.drawable.perlengkapan_pinset),
        PerlengkapanModel("Sarung Tangan Medis", "Rp 30.000", R.drawable.perlengkapan_sarung_tangan_medis),
        PerlengkapanModel("Masker Medis", "Rp 22.000", R.drawable.perlengkapan_masker_medis),
        PerlengkapanModel("Termometer Digital", "Rp 45.000", R.drawable.perlengkapan_termometer_digital),
        PerlengkapanModel("Kompres Dingin Instan", "Rp 17.000", R.drawable.perlengkapan_kompres_dingin_instan),
        PerlengkapanModel("Kotak P3K Lengkap", "Rp 85.000", R.drawable.perlengkapan_kotak_p3k_lengkap)
    )
}
