package com.example.aptiace.domain.repository

interface AuthRepository {
    suspend fun loginAsGuest(): Result<Unit>
    suspend fun checkAuthStatus(): Result<Boolean>
}
