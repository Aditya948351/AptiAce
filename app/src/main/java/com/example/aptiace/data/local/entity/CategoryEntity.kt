package com.example.aptiace.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val orderIndex: Int,
    val iconUrl: String? = null
)
