package com.example.usersapp.domain

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val username: String,
    val email: String,
    val name: String,
)
