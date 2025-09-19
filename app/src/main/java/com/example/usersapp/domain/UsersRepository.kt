package com.example.usersapp.domain

interface UsersRepository {
    suspend fun getUsers(): List<User>
}