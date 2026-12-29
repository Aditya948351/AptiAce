package com.example.aptiace.di

import com.example.aptiace.data.repository.AssessmentRepositoryImpl
import com.example.aptiace.data.repository.CourseRepositoryImpl
import com.example.aptiace.data.repository.LessonRepositoryImpl
import com.example.aptiace.domain.repository.AssessmentRepository
import com.example.aptiace.domain.repository.CourseRepository
import com.example.aptiace.domain.repository.LessonRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindLessonRepository(
        lessonRepositoryImpl: LessonRepositoryImpl
    ): LessonRepository

    @Binds
    @Singleton
    abstract fun bindAssessmentRepository(
        assessmentRepositoryImpl: AssessmentRepositoryImpl
    ): AssessmentRepository

    @Binds
    @Singleton
    abstract fun bindCourseRepository(
        courseRepositoryImpl: CourseRepositoryImpl
    ): CourseRepository
}
