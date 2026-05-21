package com.example.task3module6.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    @SerialName("username") val username: String,
    @SerialName("password") val password: String,
    @SerialName("expiresInMins") val expiresInMins: Int = 60
)

@Serializable
data class LoginResponseDto(
    @SerialName("id") val id: Int,
    @SerialName("username") val username: String,
    @SerialName("email") val email: String,
    @SerialName("firstName") val firstName: String,
    @SerialName("lastName") val lastName: String,
    @SerialName("gender") val gender: String,
    @SerialName("image") val image: String,
    @SerialName("token") val token: String,
    @SerialName("refreshToken") val refreshToken: String
)

@Serializable
data class UsersResponseDto(
    @SerialName("users") val users: List<UserDto>,
    @SerialName("total") val total: Int,
    @SerialName("skip") val skip: Int,
    @SerialName("limit") val limit: Int
)

@Serializable
data class UserDto(
    @SerialName("id") val id: Int,
    @SerialName("firstName") val firstName: String,
    @SerialName("lastName") val lastName: String,
    @SerialName("username") val username: String,
    @SerialName("email") val email: String,
    @SerialName("phone") val phone: String = "",
    @SerialName("age") val age: Int = 0,
    @SerialName("gender") val gender: String = "",
    @SerialName("image") val image: String,
    @SerialName("address") val address: AddressDto? = null,
    @SerialName("company") val company: CompanyDto? = null
)

@Serializable
data class AddressDto(
    @SerialName("city") val city: String = "",
    @SerialName("country") val country: String = ""
)

@Serializable
data class CompanyDto(
    @SerialName("name") val name: String = "",
    @SerialName("department") val department: String = ""
)
