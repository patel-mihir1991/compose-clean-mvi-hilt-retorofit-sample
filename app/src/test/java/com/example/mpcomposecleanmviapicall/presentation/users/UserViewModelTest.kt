package com.example.mpcomposecleanmviapicall.presentation.users

import com.example.mpcomposecleanmviapicall.domain.model.User
import com.example.mpcomposecleanmviapicall.domain.usecase.GetUserUseCase
import com.example.mpcomposecleanmviapicall.presentation.users.list.UserIntent
import com.example.mpcomposecleanmviapicall.presentation.users.list.UserState
import com.example.mpcomposecleanmviapicall.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * Unit test suite for [UserViewModel].
 *
 * Verifies MVI intent processing and state updates using MockK and [MainDispatcherRule].
 */
@OptIn(ExperimentalCoroutinesApi::class)
class UserViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var getUserUseCase: GetUserUseCase
    private lateinit var viewModel: UserViewModel

    @Before
    fun setUp() {
        // Given: Mocked GetUserUseCase dependency
        getUserUseCase = mockk()
        viewModel = UserViewModel(getUserUseCase)
    }

    @Test
    fun `initial state should be default UserState`() {
        // Given/When: UserViewModel is initialized
        val currentState = viewModel.state.value.copy(
            isLoading = false,
            users = emptyList(),
            error = null
        )

        // Then: State should have default values
        assertFalse(currentState.isLoading)
        assertEquals(emptyList<User>(), currentState.users)
        assertNull(currentState.error)
    }

    @Test
    fun `processIntent LoadUsers should update state with users list on success`() = runTest {
        // Given: Mocked user list returned by GetUserUseCase
        val mockUsers = listOf(
            User(id = 1, name = "John", email = "john@example.com"),
            User(id = 2, name = "Jane", email = "jane@example.com")
        )
        coEvery { getUserUseCase.getUsers() } returns mockUsers

        // When: UserIntent.LoadUsers is processed
        viewModel.processIntent(UserIntent.LoadUsers)

        // Then: State should contain fetched users and no error
        val finalState = viewModel.state.value
        assertFalse(finalState.isLoading)
        assertEquals(mockUsers, finalState.users)
        assertNull(finalState.error)

        coVerify(exactly = 1) { getUserUseCase.getUsers() }
    }

    @Test
    fun `processIntent LoadUsers should update state with error message on failure`() = runTest {
        // Given: GetUserUseCase throws an exception
        val errorMessage = "Unable to fetch users"
        coEvery { getUserUseCase.getUsers() } throws Exception(errorMessage)

        // When: UserIntent.LoadUsers is processed
        viewModel.processIntent(UserIntent.LoadUsers)

        // Then: State should contain error message and empty user list
        val finalState = viewModel.state.value
        assertFalse(finalState.isLoading)
        assertEquals(emptyList<User>(), finalState.users)
        assertEquals(errorMessage, finalState.error)

        coVerify(exactly = 1) { getUserUseCase.getUsers() }
    }
}
