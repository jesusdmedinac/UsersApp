package com.example.usersapp.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun UsersApp(
    usersViewModel: UsersViewModel
) {
    val usersState by usersViewModel.state.collectAsState()
    val users = usersState.users

    LaunchedEffect(Unit) {
        usersViewModel.onLoad()
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp)
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(users) { user ->
                ListItem(
                    headlineContent = {
                        Text(user.name)
                    },
                    supportingContent = {
                        Text(user.email)
                    },
                    overlineContent = {
                        Text(user.username)
                    }
                )
            }
        }
    }
}