package com.example.aptiace.domain.usecase.assessment

import com.example.aptiace.data.local.entity.QuestionEntity
import com.example.aptiace.domain.repository.AssessmentRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAssessmentQuestionsUseCase @Inject constructor(
    private val assessmentRepository: AssessmentRepository
) {
    operator fun invoke(topicId: String): Flow<List<QuestionEntity>> {
        return assessmentRepository.getAssessmentQuestions(topicId)
    }
}
