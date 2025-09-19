package com.example.usersapp.data

import com.example.usersapp.domain.User
import com.example.usersapp.domain.UsersRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode

class UsersRepositoryImpl(
    private val httpClient: HttpClient,
) : UsersRepository {
    override suspend fun getUsers(): List<User> {
        val response = httpClient.get("https://jsonplaceholder.typicode.com/users")
        return when {
            response.status == HttpStatusCode.OK -> {
                response.body<List<User>>()
            }
            else -> emptyList()
        }
    }
}