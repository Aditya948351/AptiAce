package com.example.aptiace.data.repository

import com.example.aptiace.data.local.datastore.DataStoreManager
import com.example.aptiace.domain.repository.AuthRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : AuthRepository {

    override suspend fun loginAsGuest(): Result<Unit> {
        return try {
            // For now, guest login just persists local session
            dataStoreManager.saveAuthSession(isLoggedIn = true, isGuest = true)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun checkAuthStatus(): Result<Boolean> {
        return try {
            val isLoggedIn = dataStoreManager.isLoggedInFlow.first()
            Result.success(isLoggedIn)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
