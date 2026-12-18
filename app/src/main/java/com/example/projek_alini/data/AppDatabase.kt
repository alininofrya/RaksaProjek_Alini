package com.example.projek_alini.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.projek_alini.data.dao.EmergencyContactDao
import com.example.projek_alini.data.dao.EmergencyProfileDao
import com.example.projek_alini.data.entity.EmergencyContact
import com.example.projek_alini.data.entity.EmergencyProfile

@Database(
    entities = [EmergencyProfile::class, EmergencyContact::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun profileDao(): EmergencyProfileDao
    abstract fun contactDao(): EmergencyContactDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                )
                    // Versi 2 mengganti tabel notes dengan tabel profil dan kontak darurat
                    .fallbackToDestructiveMigration(true)
                    .build().also { INSTANCE = it }
            }
        }
    }
}
