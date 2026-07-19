package com.example.mpcomposecleanmviapicall.data.repository

import com.example.mpcomposecleanmviapicall.data.remote.api.UserApi
import com.example.mpcomposecleanmviapicall.data.remote.dto.UserDto
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.io.IOException

/**
 * Unit test suite for [UserRepositoryImpl].
 *
 * Verifies repository logic using MockK to mock [UserApi].
 */
class UserRepositoryImplTest {

    private lateinit var userApi: UserApi
    private lateinit var userRepository: UserRepositoryImpl

    @Before
    fun setUp() {
        // Given: Mocked UserApi dependency
        userApi = mockk()
        userRepository = UserRepositoryImpl(userApi)
    }

    @Test
    fun `getUsers should fetch DTOs from UserApi and return mapped domain models`() = runTest {
        // Given: Mocked list of UserDto response from UserApi
        val dtoList = listOf(
            UserDto(id = 1, name = "John Doe", email = "john@example.com"),
            UserDto(id = 2, name = "Jane Doe", email = "jane@example.com")
        )
        coEvery { userApi.getUsers() } returns dtoList

        // When: Calling repository.getUsers()
        val result = userRepository.getUsers()

        // Then: Resulting list size and content should match mapped domain models
        assertEquals(2, result.size)
        assertEquals(1, result[0].id)
        assertEquals("John Doe", result[0].name)
        assertEquals("john@example.com", result[0].email)

        assertEquals(2, result[1].id)
        assertEquals("Jane Doe", result[1].name)
        assertEquals("jane@example.com", result[1].email)

        // Verify that userApi.getUsers() was called exactly once
        coVerify(exactly = 1) { userApi.getUsers() }
    }

    @Test(expected = IOException::class)
    fun `getUsers should propagate exception when UserApi fails`() = runTest {
        // Given: UserApi throws an IOException
        coEvery { userApi.getUsers() } throws IOException("Network Failure")

        // When: Calling repository.getUsers()
        userRepository.getUsers()

        // Then: IOException is thrown (asserted by expected exception)
        coVerify(exactly = 1) { userApi.getUsers() }
    }
}
