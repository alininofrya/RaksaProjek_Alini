package com.example.projek_alini.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.projek_alini.data.entity.EmergencyProfile

@Dao
interface EmergencyProfileDao {
    @Query("SELECT * FROM emergency_profile WHERE id = 1")
    suspend fun get(): EmergencyProfile?

    // REPLACE: menyimpan baru sekaligus mengubah data yang sudah ada
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(profile: EmergencyProfile)

    @Delete
    suspend fun delete(profile: EmergencyProfile)
}
