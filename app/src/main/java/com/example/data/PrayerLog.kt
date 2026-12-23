package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prayer_logs")
data class PrayerLog(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val date: String,
    val prayerName: String,
    val isCompleted: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
