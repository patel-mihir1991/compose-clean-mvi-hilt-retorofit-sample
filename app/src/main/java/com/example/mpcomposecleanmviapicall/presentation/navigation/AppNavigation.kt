package com.example.mpcomposecleanmviapicall.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mpcomposecleanmviapicall.presentation.users.details.UserDetailScreen
import com.example.mpcomposecleanmviapicall.presentation.users.list.UserScreen

@Preview(showBackground = true)
@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.USER_LIST
    ){
        composable(Routes.USER_LIST){
            UserScreen(
                navController = navController
            )
        }

        composable("${Routes.USER_DETAIL}/{userId}"){ arg ->
            val userId = arg.arguments?.getString("userId")!!
            UserDetailScreen(userId,navController)
        }
    }
}