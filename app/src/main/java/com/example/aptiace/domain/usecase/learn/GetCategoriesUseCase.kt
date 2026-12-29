package com.example.aptiace.domain.usecase.learn

import com.example.aptiace.data.local.entity.CategoryEntity
import com.example.aptiace.domain.repository.CourseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val courseRepository: CourseRepository
) {
    operator fun invoke(): Flow<List<CategoryEntity>> {
        return courseRepository.getCategories()
    }
}
