package com.example.task3module6.domain.model

data class User(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val phone: String,
    val age: Int,
    val gender: String,
    val image: String,
    val city: String,
    val country: String,
    val company: String,
    val department: String
) {
    val fullName: String get() = "$firstName $lastName"
}

data class AuthResult(
    val token: String,
    val user: User
)
