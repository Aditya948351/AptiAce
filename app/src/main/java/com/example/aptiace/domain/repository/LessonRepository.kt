package com.example.aptiace.domain.repository

import com.example.aptiace.data.local.entity.LessonEntity
import kotlinx.coroutines.flow.Flow

interface LessonRepository {
    fun getLessonsForTopic(topicId: String): Flow<List<LessonEntity>>
}
