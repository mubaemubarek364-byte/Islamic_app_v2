package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasbihs")
data class Tasbih(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val count: Int = 0,
    val target: Int = 33,
    val timestamp: Long = System.currentTimeMillis()
)
