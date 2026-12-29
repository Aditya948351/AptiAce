package com.example.aptiace.presentation.feature.lesson

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aptiace.data.local.entity.LessonEntity
import com.example.aptiace.domain.usecase.lesson.GetLessonsForTopicUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LessonState(
    val isLoading: Boolean = true,
    val lessons: List<LessonEntity> = emptyList(),
    val currentLessonIndex: Int = 0,
    val error: String? = null
)

@HiltViewModel
class LessonViewModel @Inject constructor(
    private val getLessonsForTopicUseCase: GetLessonsForTopicUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LessonState())
    val uiState: StateFlow<LessonState> = _uiState.asStateFlow()

    fun loadLessonsForTopic(topicId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getLessonsForTopicUseCase(topicId)
                .catch { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                }
                .collect { lessons ->
                    _uiState.update { 
                        it.copy(isLoading = false, lessons = lessons) 
                    }
                }
        }
    }
    
    fun onPageChanged(index: Int) {
        _uiState.update { it.copy(currentLessonIndex = index) }
    }
}
