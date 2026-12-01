package com.example.projek_alini.data.api

import com.example.projek_alini.data.model.Riwayat
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query

interface RiwayatApiService {
    @Headers("Accept-Profile: mobile")
    @GET("riwayat")
    suspend fun getRiwayatList(
        @Header("apikey") apiKey: String,
        @Query("select") columns: String = "*",
        @Query("order") order: String = "id.desc"
    ): List<Riwayat>

    @Headers("Content-Profile: mobile")
    @POST("riwayat")
    suspend fun addRiwayat(
        @Header("apikey") apiKey: String,
        @Body body: Map<String, String>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @PATCH("riwayat")
    suspend fun editRiwayat(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String,
        @Body body: Map<String, String>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @DELETE("riwayat")
    suspend fun deleteRiwayat(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String
    ): Response<Unit>
}
