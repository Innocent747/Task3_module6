package com.example.task3module6.domain.repository

import com.example.task3module6.domain.model.AuthResult
import com.example.task3module6.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(username: String, password: String): AuthResult
    suspend fun logout()
    fun getTokenFlow(): Flow<String?>
    suspend fun getUsers(): List<User>
    suspend fun getUserById(id: Int): User
}
