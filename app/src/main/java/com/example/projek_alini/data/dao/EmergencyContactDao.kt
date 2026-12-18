package com.example.projek_alini.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.projek_alini.data.entity.EmergencyContact

@Dao
interface EmergencyContactDao {
    @Query("SELECT * FROM emergency_contact ORDER BY name ASC")
    suspend fun getAll(): List<EmergencyContact>

    @Insert
    suspend fun insert(contact: EmergencyContact)

    @Update
    suspend fun update(contact: EmergencyContact)

    @Delete
    suspend fun delete(contact: EmergencyContact)
}
