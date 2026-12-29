package com.example.aptiace.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "topics",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("categoryId")]
)
data class TopicEntity(
    @PrimaryKey
    val id: String,
    val categoryId: String,
    val title: String,
    val description: String,
    val difficulty: String,
    val orderIndex: Int,
    val estimatedTimeMinutes: Int,
    val updatedAt: Long
)
