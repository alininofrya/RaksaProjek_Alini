package com.example.projek_alini.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // GANTI dengan Project URL dan publishable key milik project Supabase sendiri.
    // Jangan gunakan secret key / service_role key pada aplikasi Android.
    const val BASE_URL = "https://GANTI_PROJECT_REF.supabase.co/rest/v1/"
    const val API_KEY = "sb_publishable_GANTI_DENGAN_KEY"

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val service: NoteApiService by lazy {
        retrofit.create(NoteApiService::class.java)
    }

    val riwayatService: RiwayatApiService by lazy {
        retrofit.create(RiwayatApiService::class.java)
    }
}
