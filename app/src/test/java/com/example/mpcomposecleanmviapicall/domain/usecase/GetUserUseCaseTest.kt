package com.example.mpcomposecleanmviapicall.domain.usecase

import com.example.mpcomposecleanmviapicall.domain.model.User
import com.example.mpcomposecleanmviapicall.domain.repository.UserRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

/**
 * Unit test suite for [GetUserUseCase].
 *
 * Verifies use case execution by mocking [UserRepository] with MockK.
 */
class GetUserUseCaseTest {

    private lateinit var userRepository: UserRepository
    private lateinit var getUserUseCase: GetUserUseCase

    @Before
    fun setUp() {
        // Given: Mocked UserRepository instance
        userRepository = mockk()
        getUserUseCase = GetUserUseCase(userRepository)
    }

    @Test
    fun `getUsers should return list of users from UserRepository`() = runTest {
        // Given: Mocked domain users returned by repository
        val expectedUsers = listOf(
            User(id = 1, name = "Alice", email = "alice@example.com"),
            User(id = 2, name = "Bob", email = "bob@example.com")
        )
        coEvery { userRepository.getUsers() } returns expectedUsers

        // When: Calling getUserUseCase.getUsers()
        val result = getUserUseCase.getUsers()

        // Then: The returned list should match expected users
        assertEquals(expectedUsers, result)

        // Verify repository interaction
        coVerify(exactly = 1) { userRepository.getUsers() }
    }

    @Test(expected = Exception::class)
    fun `getUsers should rethrow exception thrown by UserRepository`() = runTest {
        // Given: Repository throws an exception
        coEvery { userRepository.getUsers() } throws Exception("Database unavailable")

        // When: Executing use case
        getUserUseCase.getUsers()

        // Then: Exception is thrown
        coVerify(exactly = 1) { userRepository.getUsers() }
    }
}
