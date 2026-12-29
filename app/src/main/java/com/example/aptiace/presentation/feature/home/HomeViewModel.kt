package com.example.aptiace.presentation.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aptiace.data.local.entity.TopicEntity
import com.example.aptiace.domain.usecase.home.GetHomeDashboardDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeState(
    val isLoading: Boolean = true,
    val userName: String = "",
    val currentStreak: Int = 0,
    val recentTopics: List<TopicEntity> = emptyList(),
    val errorMessage: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getHomeDashboardDataUseCase: GetHomeDashboardDataUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeState())
    val uiState: StateFlow<HomeState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            // Dummy Data for visual scaffolding
            val dummyCategories = listOf(
                TopicEntity("1", "cat_1", "Quantitative Aptitude", "Number System, Algebra, Geometry", "Beginner", 1, 30, 0L),
                TopicEntity("2", "cat_2", "Logical Reasoning", "Puzzles, Sequences, Blood Relations", "Beginner", 2, 30, 0L),
                TopicEntity("3", "cat_3", "Verbal Ability", "Grammar, Vocabulary, Comprehension", "Beginner", 3, 30, 0L),
                TopicEntity("4", "cat_4", "Data Interpretation", "Charts, Graphs, Tables", "Beginner", 4, 30, 0L),
                TopicEntity("5", "cat_5", "General Aptitude", "Spatial & Abstract Reasoning", "Beginner", 5, 30, 0L)
            )

            _uiState.update {
                it.copy(
                    isLoading = false,
                    userName = "Student",
                    currentStreak = 3,
                    recentTopics = dummyCategories
                )
            }
        }
    }
}
