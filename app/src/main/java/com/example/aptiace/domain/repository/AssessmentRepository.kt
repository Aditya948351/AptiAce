package com.example.aptiace.domain.repository

import com.example.aptiace.data.local.entity.QuestionEntity
import kotlinx.coroutines.flow.Flow

interface AssessmentRepository {
    fun getAssessmentQuestions(topicId: String): Flow<List<QuestionEntity>>
}
