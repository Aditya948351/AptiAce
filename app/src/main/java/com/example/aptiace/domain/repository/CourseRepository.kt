package com.example.aptiace.domain.repository

import com.example.aptiace.data.local.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow

interface CourseRepository {
    fun getCategories(): Flow<List<CategoryEntity>>
}
