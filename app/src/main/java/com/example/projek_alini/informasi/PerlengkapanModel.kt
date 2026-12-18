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
        PerlengkapanModel("Perban Elastis", "Rp 15.000", R.drawable.pf_perban),
        PerlengkapanModel("Kasa Steril", "Rp 8.000", R.drawable.pf_kasa),
        PerlengkapanModel("Plester Luka", "Rp 10.000", R.drawable.pf_plester),
        PerlengkapanModel("Cairan Antiseptik", "Rp 20.000", R.drawable.pf_antiseptik),
        PerlengkapanModel("Alkohol 70%", "Rp 12.000", R.drawable.pf_alkohol),
        PerlengkapanModel("Gunting Medis", "Rp 25.000", R.drawable.pf_gunting),
        PerlengkapanModel("Pinset", "Rp 18.000", R.drawable.pf_pinset),
        PerlengkapanModel("Sarung Tangan Medis", "Rp 30.000", R.drawable.pf_sarung),
        PerlengkapanModel("Masker Medis", "Rp 22.000", R.drawable.pf_masker),
        PerlengkapanModel("Termometer Digital", "Rp 45.000", R.drawable.pf_termometer),
        PerlengkapanModel("Kompres Dingin Instan", "Rp 17.000", R.drawable.pf_kompres),
        PerlengkapanModel("Kotak P3K Lengkap", "Rp 85.000", R.drawable.pf_kotak)
    )
}
