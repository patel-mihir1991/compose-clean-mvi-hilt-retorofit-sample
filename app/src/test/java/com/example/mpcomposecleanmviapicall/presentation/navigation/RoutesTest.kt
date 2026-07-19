package com.example.mpcomposecleanmviapicall.presentation.navigation

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Unit test suite for [Routes].
 *
 * Verifies route constants and formatted navigation route strings.
 */
class RoutesTest {

    @Test
    fun `USER_LIST route constant should match expected route string`() {
        // Given/When: Accessing USER_LIST route constant
        val userListRoute = Routes.USER_LIST

        // Then: Should equal "userList"
        assertEquals("userList", userListRoute)
    }

    @Test
    fun `USER_DETAIL route constant should match base detail route`() {
        // Given/When: Accessing USER_DETAIL route constant
        val userDetailRoute = Routes.USER_DETAIL

        // Then: Should equal "userDetail"
        assertEquals("userDetail", userDetailRoute)
    }

    @Test
    fun `userDetail helper function should return correctly formatted route with parameter`() {
        // Given: Sample userId
        val userId = "42"

        // When: Calling Routes.userDetail(userId)
        val formattedRoute = Routes.userDetail(userId)

        // Then: Should format as "userDetail/42"
        assertEquals("userDetail/42", formattedRoute)
    }
}
