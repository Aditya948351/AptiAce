package com.example.aptiace.data.repository

import com.example.aptiace.data.local.dao.LessonDao
import com.example.aptiace.data.local.entity.LessonEntity
import com.example.aptiace.domain.repository.LessonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LessonRepositoryImpl @Inject constructor(
    private val lessonDao: LessonDao
) : LessonRepository {
    override fun getLessonsForTopic(topicId: String): Flow<List<LessonEntity>> {
        return lessonDao.getLessonsByTopicId(topicId)
    }
}
