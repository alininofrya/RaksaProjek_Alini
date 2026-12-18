package com.example.projek_alini.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

// Profil darurat hanya satu per perangkat, jadi id dikunci bernilai 1
@Entity(tableName = "emergency_profile")
data class EmergencyProfile(
    @PrimaryKey val id: Int = 1,
    val fullName: String,
    val bloodType: String,
    val allergies: String,
    val medicalInfo: String
)
