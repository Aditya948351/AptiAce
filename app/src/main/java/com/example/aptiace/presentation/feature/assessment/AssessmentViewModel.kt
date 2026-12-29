package com.example.aptiace.presentation.feature.assessment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aptiace.data.local.entity.QuestionEntity
import com.example.aptiace.domain.usecase.assessment.GetAssessmentQuestionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AssessmentState {
    object Loading : AssessmentState()
    data class Active(
        val questions: List<QuestionEntity>,
        val currentIndex: Int,
        val selectedAnswer: String?,
        val timeLeftSeconds: Int
    ) : AssessmentState()
    data class Result(
        val score: Int,
        val passed: Boolean
    ) : AssessmentState()
    data class Error(val message: String) : AssessmentState()
}

@HiltViewModel
class AssessmentViewModel @Inject constructor(
    private val getAssessmentQuestionsUseCase: GetAssessmentQuestionsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<AssessmentState>(AssessmentState.Loading)
    val uiState: StateFlow<AssessmentState> = _uiState.asStateFlow()

    fun startAssessment(topicId: String) {
        viewModelScope.launch {
            _uiState.update { AssessmentState.Loading }
            getAssessmentQuestionsUseCase(topicId)
                .catch { error ->
                    _uiState.update { AssessmentState.Error(error.message ?: "Unknown Error") }
                }
                .collect { questions ->
                    if (questions.isEmpty()) {
                        _uiState.update { AssessmentState.Error("No questions found.") }
                    } else {
                        _uiState.update { 
                            AssessmentState.Active(
                                questions = questions,
                                currentIndex = 0,
                                selectedAnswer = null,
                                timeLeftSeconds = 600 // 10 minutes
                            ) 
                        }
                        startTimer()
                    }
                }
        }
    }
    
    private fun startTimer() {
        viewModelScope.launch {
            while (true) {
                delay(1000)
                val currentState = _uiState.value
                if (currentState is AssessmentState.Active) {
                    if (currentState.timeLeftSeconds > 0) {
                        _uiState.update { 
                            currentState.copy(timeLeftSeconds = currentState.timeLeftSeconds - 1) 
                        }
                    } else {
                        // Time is up, auto-submit
                        submitAssessment(currentState)
                        break
                    }
                } else {
                    break
                }
            }
        }
    }

    private fun submitAssessment(currentState: AssessmentState.Active) {
        // Calculate score logic here based on currentState.questions
        _uiState.update { AssessmentState.Result(score = 80, passed = true) }
    }
}
