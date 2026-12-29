package com.example.aptiace.data.repository

import com.example.aptiace.data.local.dao.QuestionDao
import com.example.aptiace.data.local.entity.QuestionEntity
import com.example.aptiace.domain.repository.AssessmentRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AssessmentRepositoryImpl @Inject constructor(
    private val questionDao: QuestionDao
) : AssessmentRepository {
    override fun getAssessmentQuestions(topicId: String): Flow<List<QuestionEntity>> {
        return questionDao.getAssessmentQuestions(topicId)
    }
}
