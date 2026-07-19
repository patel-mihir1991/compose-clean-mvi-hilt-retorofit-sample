package com.example.mpcomposecleanmviapicall.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

/**
 * Unit test suite for [User] domain model.
 *
 * Verifies object creation, field accessors, copy operations, and equality.
 */
class UserTest {

    @Test
    fun `User properties should be accurately assigned`() {
        // Given: User parameters
        val id = 1
        val name = "Test User"
        val email = "test@example.com"

        // When: Creating User domain object
        val user = User(id = id, name = name, email = email)

        // Then: Values match constructor arguments
        assertEquals(id, user.id)
        assertEquals(name, user.name)
        assertEquals(email, user.email)
    }

    @Test
    fun `User equality and copy should operate correctly`() {
        // Given: Two identical User instances
        val user1 = User(id = 10, name = "Alex", email = "alex@test.com")
        val user2 = User(id = 10, name = "Alex", email = "alex@test.com")

        // When: Creating a modified copy
        val user3 = user1.copy(name = "Alexander")

        // Then: Identical users match, modified copy differs
        assertEquals(user1, user2)
        assertNotEquals(user1, user3)
        assertEquals("Alexander", user3.name)
        assertEquals(user1.id, user3.id)
    }
}
