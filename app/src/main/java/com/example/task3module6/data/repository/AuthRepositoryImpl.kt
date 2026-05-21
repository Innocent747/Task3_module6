package com.example.task3module6.data.repository

import com.example.task3module6.data.local.TokenDataStore
import com.example.task3module6.data.remote.api.DummyJsonApi
import com.example.task3module6.data.remote.dto.UserDto
import com.example.task3module6.domain.model.AuthResult
import com.example.task3module6.domain.model.User
import com.example.task3module6.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: DummyJsonApi,
    private val tokenDataStore: TokenDataStore
) : AuthRepository {

    override suspend fun login(username: String, password: String): AuthResult {
        val response = api.login(username, password)
        tokenDataStore.saveToken(response.token)
        return AuthResult(
            token = response.token,
            user = User(
                id = response.id,
                firstName = response.firstName,
                lastName = response.lastName,
                username = response.username,
                email = response.email,
                phone = "",
                age = 0,
                gender = response.gender,
                image = response.image,
                city = "",
                country = "",
                company = "",
                department = ""
            )
        )
    }

    override suspend fun logout() {
        tokenDataStore.clearToken()
    }

    override fun getTokenFlow(): Flow<String?> = tokenDataStore.tokenFlow

    override suspend fun getUsers(): List<User> {
        val token = tokenDataStore.tokenFlow.first() ?: error("Не авторизован")
        return api.getUsers(token).users.map { it.toDomain() }
    }

    override suspend fun getUserById(id: Int): User {
        val token = tokenDataStore.tokenFlow.first() ?: error("Не авторизован")
        return api.getUserById(id, token).toDomain()
    }

    private fun UserDto.toDomain() = User(
        id = id,
        firstName = firstName,
        lastName = lastName,
        username = username,
        email = email,
        phone = phone,
        age = age,
        gender = gender,
        image = image,
        city = address?.city ?: "",
        country = address?.country ?: "",
        company = company?.name ?: "",
        department = company?.department ?: ""
    )
}
