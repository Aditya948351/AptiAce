package com.example.aptiace.domain.usecase.home

import com.example.aptiace.data.local.entity.TopicEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

data class DashboardData(
    val userName: String,
    val currentStreak: Int,
    val recentTopics: List<TopicEntity>
)

class GetHomeDashboardDataUseCase @Inject constructor() {
    
    // In a real implementation, this would combine flows from UserRepository and TopicRepository
    operator fun invoke(): Flow<DashboardData> = flow {
        // Mock data for Sprint 2 scaffolding to ensure UI renders
        emit(
            DashboardData(
                userName = "Achiever",
                currentStreak = 12,
                recentTopics = emptyList()
            )
        )
    }
}
