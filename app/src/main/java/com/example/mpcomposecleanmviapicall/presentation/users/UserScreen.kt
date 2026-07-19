package com.example.mpcomposecleanmviapicall.presentation.users

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.mpcomposecleanmviapicall.domain.model.User
import com.example.mpcomposecleanmviapicall.presentation.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen(
    navController: NavController,
    viewModel: UserViewModel = hiltViewModel(),
){
    val state  by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.processIntent(UserIntent.LoadUsers)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Users")
                }
            )
        }
    ){ padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ){
            when{
                state.isLoading ->{
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                state.error != null ->{
                    Text(
                        text = state.error!!
                    )
                }

                else ->{
                    val listState  = rememberLazyListState()
                    LazyColumn(state = listState){
                        items(state.users) {user->
                            UserItem(user,
                                onClick = {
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
    user: User,
    onClick: (User) -> Unit
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                onClick(user)
            }
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = user.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = user.email,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}