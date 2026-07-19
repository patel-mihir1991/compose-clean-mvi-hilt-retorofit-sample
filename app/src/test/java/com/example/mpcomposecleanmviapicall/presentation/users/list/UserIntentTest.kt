package com.example.mpcomposecleanmviapicall.presentation.users.list

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit test suite for [UserIntent].
 *
 * Verifies MVI Intent sealed class type integrity and singleton object behavior.
 */
class UserIntentTest {

    @Test
    fun `UserIntent LoadUsers object should be singleton instance of UserIntent`() {
        // Given: References to UserIntent.LoadUsers
        val intent1: UserIntent = UserIntent.LoadUsers
        val intent2: UserIntent = UserIntent.LoadUsers

        // Then: Should be identical singleton instance
        assertEquals(intent1, intent2)
        assertTrue(intent1 is UserIntent)
    }
}
