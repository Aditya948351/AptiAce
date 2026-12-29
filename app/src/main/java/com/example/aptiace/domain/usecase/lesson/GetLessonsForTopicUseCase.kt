package com.example.aptiace.domain.usecase.lesson

import com.example.aptiace.data.local.entity.LessonEntity
import com.example.aptiace.domain.repository.LessonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLessonsForTopicUseCase @Inject constructor(
    private val lessonRepository: LessonRepository
) {
    operator fun invoke(topicId: String): Flow<List<LessonEntity>> {
        return lessonRepository.getLessonsForTopic(topicId)
    }
}
