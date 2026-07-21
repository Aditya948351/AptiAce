package com.example.aptiace.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "topics")
data class TopicEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String, // e.g. "Quantitative", "Logical", "Verbal"
    val isCompleted: Boolean = false,
    val masteryLevel: Int = 0 // 0 = none, 4 = completed, 5 = gold mastery
)
