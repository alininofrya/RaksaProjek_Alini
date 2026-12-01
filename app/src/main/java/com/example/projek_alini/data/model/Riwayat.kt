package com.example.projek_alini.data.model

import com.google.gson.annotations.SerializedName

data class Riwayat(
    val id: Long,
    val kondisi: String,
    val tindakan: String,
    val keterangan: String,
    @SerializedName("create_at")
    val createAt: String? = null
)
