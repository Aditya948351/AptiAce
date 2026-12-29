package com.example.aptiace.data.repository

import com.example.aptiace.data.local.dao.CategoryDao
import com.example.aptiace.data.local.entity.CategoryEntity
import com.example.aptiace.domain.repository.CourseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CourseRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao
) : CourseRepository {
    override fun getCategories(): Flow<List<CategoryEntity>> {
        return categoryDao.getAllCategories()
    }
}
