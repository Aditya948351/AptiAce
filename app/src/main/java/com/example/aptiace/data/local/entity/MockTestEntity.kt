package com.example.aptiace.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mock_tests")
data class MockTestEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val durationMinutes: Int,
    val totalQuestions: Int
)
