package com.example.aptiace.domain.usecase.auth

import com.example.aptiace.domain.repository.AuthRepository
import javax.inject.Inject

class LoginAsGuestUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): Result<Unit> {
        return authRepository.loginAsGuest()
    }
}
