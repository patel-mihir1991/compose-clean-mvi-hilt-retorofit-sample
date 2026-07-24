package com.example.mpcomposecleanmviapicall.presentation.users.list

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.mpcomposecleanmviapicall.domain.model.User
import org.junit.Before
import org.junit.Rule
import org.junit.Test


class UserScreenKtTest{
    @get:Rule
    val composeTestRule = createComposeRule()
    private lateinit var testNavController: TestNavHostController

    private fun createNavController(context: Context): TestNavHostController {
        return TestNavHostController(context).apply {
            navigatorProvider.addNavigator(ComposeNavigator())
        }
    }

    @Test
    fun loadState_shouldDisplayProgress(){
        composeTestRule.setContent {
            testNavController = createNavController(LocalContext.current)
            UserScreenContent(
                state = UserState(
                    isLoading = true
                ),
                navController = testNavController
            )
        }

        composeTestRule
            .onNodeWithTag("progress")
            .assertExists()
            .assertIsDisplayed()
    }

    @Test
    fun errorState_shouldDisplayError(){
        composeTestRule.setContent {
            testNavController = createNavController(LocalContext.current)
            UserScreenContent(
                state = UserState(
                    error = "Server Error"
                ),
                testNavController
            )
        }

        composeTestRule
            .onNodeWithTag("errorMessage")
            .assertExists()
            .assertTextEquals("Server Error")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Server Error")
            .assertExists()
    }

    @Test
    fun successState_shouldDisplayUser(){
        val usersList = listOf(
            User(
                id = 1,
                name = "Mihir",
                email = "mihir@gmail.com"
            ),
            User(
                id = 2,
                name = "Mehul",
                email = "mehul@gmail.com"
            )
        )

        composeTestRule.setContent {
            testNavController = createNavController(LocalContext.current)
            UserScreenContent(
                state = UserState(
                    users = usersList
                ),
                testNavController
            )
        }

        composeTestRule
            .onNodeWithText("Mihir")
            .assertExists()

        composeTestRule
            .onNodeWithText("mihir@gmail.com")
            .assertExists()
    }

    @Test
    fun successState_shouldShowCorrectNumberOfCards(){
        val usersList = listOf(
            User(
                id = 1,
                name = "Mihir",
                email = "mihir@gmail.com"
            ),
            User(
                id = 2,
                name = "Mehul",
                email = "mehul@gmail.com"
            )
        )
        composeTestRule.setContent {
            testNavController = createNavController(LocalContext.current)
            UserScreenContent(
                state = UserState(
                    users = usersList
                ), navController = testNavController
            )
        }

        composeTestRule
            .onAllNodesWithTag("userCard")
            .assertCountEquals(2)
    }

    @Test
    fun lazyColumn_shouldScroll(){
        val usersList = (1..100).map {
            User(
                id = it,
                name = "User $it",
                email = "user$it@gmail.com"
            )
        }

        composeTestRule.setContent{
            testNavController = createNavController(LocalContext.current)
            UserScreenContent(
                state = UserState(
                    users = usersList
                ),
                testNavController
            )
        }

        composeTestRule
            .onNodeWithTag("userList")
            .performScrollToNode(
                hasText("User 99")
            )
        composeTestRule
            .onNodeWithText("User 99")
            .assertIsDisplayed()
    }
}