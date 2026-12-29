package com.example.aptiace.presentation.feature.learn

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aptiace.data.local.entity.CategoryEntity
import com.example.aptiace.domain.usecase.learn.GetCategoriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LearnState(
    val isLoading: Boolean = true,
    val categories: List<CategoryEntity> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class LearnViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LearnState())
    val uiState: StateFlow<LearnState> = _uiState.asStateFlow()

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            // Dummy Data for visual scaffolding
            val dummySyllabus = listOf(
                CategoryEntity("1", "Number System", "HCF, LCM, Remainders", 1),
                CategoryEntity("2", "Percentages", "Profit, Loss, Discount", 2),
                CategoryEntity("3", "Time & Work", "Pipes, Cisterns, Efficiency", 3),
                CategoryEntity("4", "Algebra", "Linear & Quadratic Equations", 4),
                CategoryEntity("5", "Geometry", "Triangles, Circles, Mensuration", 5)
            )

            _uiState.update {
                it.copy(
                    isLoading = false,
                    categories = dummySyllabus
                )
            }
        }
    }
}
