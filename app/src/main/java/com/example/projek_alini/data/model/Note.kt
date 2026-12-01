package com.example.projek_alini.data.model

import com.google.gson.annotations.SerializedName

data class Note(
    val id: Long,
    val title: String,
    val content: String,
    val status: String? = null,
    @SerializedName("create_at")
    val createAt: String? = null
)
