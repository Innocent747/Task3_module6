package com.example.task3module6.data.remote.api

import com.example.task3module6.data.remote.dto.LoginRequestDto
import com.example.task3module6.data.remote.dto.LoginResponseDto
import com.example.task3module6.data.remote.dto.UserDto
import com.example.task3module6.data.remote.dto.UsersResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import javax.inject.Inject

class DummyJsonApi @Inject constructor(private val client: HttpClient) {

    companion object {
        const val BASE_URL = "https://dummyjson.com"
    }

    suspend fun login(username: String, password: String): LoginResponseDto {
        return client.post("$BASE_URL/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(LoginRequestDto(username = username, password = password))
        }.body()
    }

    suspend fun getUsers(token: String): UsersResponseDto {
        return client.get("$BASE_URL/users") {
            header("Authorization", "Bearer $token")
        }.body()
    }

    suspend fun getUserById(id: Int, token: String): UserDto {
        return client.get("$BASE_URL/users/$id") {
            header("Authorization", "Bearer $token")
        }.body()
    }
}
