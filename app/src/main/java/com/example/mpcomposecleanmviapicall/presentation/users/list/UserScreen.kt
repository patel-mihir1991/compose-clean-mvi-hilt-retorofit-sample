package com.example.mpcomposecleanmviapicall.presentation.users.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.mpcomposecleanmviapicall.domain.model.User
import com.example.mpcomposecleanmviapicall.presentation.navigation.Routes
import com.example.mpcomposecleanmviapicall.presentation.users.UserViewModel


@Composable
fun UserScreen(
    navController: NavController,
    viewModel: UserViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    UserScreenContent(
        state = state, navController = navController
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreenContent(
    state: UserState,
    navController: NavController,
) {
    Scaffold(topBar = {
        TopAppBar(title = {
            Text("Users")
        })
    }) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (state) {
                is UserState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .testTag("progress")
                    )
                }

                is UserState.Error -> {
                    Text(
                        text = state.message, modifier = Modifier.testTag("errorMessage")
                    )
                }

                is UserState.Success -> {
                    val listState = rememberSaveable(
                        saver = LazyListState.Saver
                    ) {
                        LazyListState()
                    }

                    LazyColumn(
                        state = listState, modifier = Modifier.testTag("userList")
                    ) {
                        items(state.userList) { user ->
                            UserItem(user, onClick = {
                                navController.navigate(Routes.userDetail(user.id.toString()))
                            })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UserItem(
    user: User, onClick: (User) -> Unit
) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)
        .testTag("userCard")
        .clickable {
            onClick(user)
        }) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = user.name, style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = user.email, style = MaterialTheme.typography.labelMedium
            )
        }
    }
}