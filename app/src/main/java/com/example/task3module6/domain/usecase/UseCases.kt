package com.example.task3module6.domain.usecase

import com.example.task3module6.domain.model.AuthResult
import com.example.task3module6.domain.model.User
import com.example.task3module6.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val repo: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): AuthResult =
        repo.login(username, password)
}

class LogoutUseCase @Inject constructor(private val repo: AuthRepository) {
    suspend operator fun invoke() = repo.logout()
}

class GetTokenFlowUseCase @Inject constructor(private val repo: AuthRepository) {
    operator fun invoke(): Flow<String?> = repo.getTokenFlow()
}

class GetUsersUseCase @Inject constructor(private val repo: AuthRepository) {
    suspend operator fun invoke(): List<User> = repo.getUsers()
}

class GetUserByIdUseCase @Inject constructor(private val repo: AuthRepository) {
    suspend operator fun invoke(id: Int): User = repo.getUserById(id)
}
