package com.example.projek_alini.informasi

import androidx.annotation.DrawableRes

data class PerlengkapanModel(
    val name: String,
    val price: String,
    @DrawableRes val imageRes: Int
)
