package com.example.aptiace.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val iconUrl: String,
    val isUnlocked: Boolean,
    val unlockedAt: Long?
)
