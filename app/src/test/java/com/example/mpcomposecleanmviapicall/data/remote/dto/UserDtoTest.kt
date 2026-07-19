package com.example.mpcomposecleanmviapicall.data.remote.dto

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

/**
 * Unit test suite for [UserDto].
 *
 * Verifies object creation, property access, equality, copy functionality,
 * and Gson JSON serialization/deserialization.
 */
class UserDtoTest {

    private val gson = Gson()

    @Test
    fun `userDto properties should match initialized values`() {
        // Given: Sample data for UserDto
        val id = 1
        val name = "John Doe"
        val email = "john@example.com"

        // When: Instantiating UserDto
        val userDto = UserDto(id = id, name = name, email = email)

        // Then: Properties should match input values
        assertEquals(id, userDto.id)
        assertEquals(name, userDto.name)
        assertEquals(email, userDto.email)
    }

    @Test
    fun `userDto equality and copy behavior should function correctly`() {
        // Given: Original UserDto instance
        val dto1 = UserDto(id = 1, name = "John", email = "john@test.com")
        val dto2 = UserDto(id = 1, name = "John", email = "john@test.com")

        // When: Copying with modified email
        val dto3 = dto1.copy(email = "newjohn@test.com")

        // Then: Equals should return true for identical instances and false for modified copy
        assertEquals(dto1, dto2)
        assertNotEquals(dto1, dto3)
        assertEquals("newjohn@test.com", dto3.email)
    }

    @Test
    fun `gson should correctly deserialize JSON into UserDto`() {
        // Given: Valid JSON string matching UserDto serialized names
        val json = """
            {
                "id": 101,
                "name": "Jane Smith",
                "email": "jane.smith@example.com"
            }
        """.trimIndent()

        // When: Deserializing JSON using Gson
        val userDto = gson.fromJson(json, UserDto::class.java)

        // Then: Parsed object properties must match JSON values
        assertEquals(101, userDto.id)
        assertEquals("Jane Smith", userDto.name)
        assertEquals("jane.smith@example.com", userDto.email)
    }

    @Test
    fun `gson should correctly serialize UserDto to JSON`() {
        // Given: UserDto instance
        val userDto = UserDto(id = 202, name = "Alice", email = "alice@example.com")

        // When: Serializing UserDto to JSON
        val json = gson.toJson(userDto)

        // Then: JSON string should contain expected keys and values
        val parsedDto = gson.fromJson(json, UserDto::class.java)
        assertEquals(userDto, parsedDto)
    }
}
