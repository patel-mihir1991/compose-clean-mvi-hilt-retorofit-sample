package com.example.mpcomposecleanmviapicall.presentation.users.list

import com.example.mpcomposecleanmviapicall.domain.model.User
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit test suite for [UserState].
 *
 * Verifies default state parameters and copy immutability helpers.
 */
class UserStateTest {

    @Test
    fun `UserState default values should be correct`() {
        // Given/When: Default UserState instantiation
        val state = UserState()

        // Then: Defaults must be isLoading=false, empty users list, and null error
        assertFalse(state.isLoading)
        assertTrue(state.users.isEmpty())
        assertNull(state.error)
    }

    @Test
    fun `UserState copy should modify requested fields only`() {
        // Given: Default UserState
        val initialState = UserState()
        val mockUsers = listOf(User(1, "Name", "email@test.com"))

        // When: Copying state with updated values
        val loadingState = initialState.copy(isLoading = true)
        val successState = loadingState.copy(isLoading = false, users = mockUsers)
        val errorState = successState.copy(error = "Something failed")

        // Then: Modifications reflect accurately
        assertTrue(loadingState.isLoading)
        assertFalse(successState.isLoading)
        assertEquals(mockUsers, successState.users)
        assertEquals("Something failed", errorState.error)
    }
}
