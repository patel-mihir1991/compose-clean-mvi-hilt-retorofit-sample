package com.example.mpcomposecleanmviapicall.data.remote.mapper

import com.example.mpcomposecleanmviapicall.data.remote.dto.UserDto
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Unit test suite for [UserDtoMapper] extension functions.
 *
 * Verifies mapping from [UserDto] network model to [User] domain model.
 */
class UserDtoMapperTest {

    @Test
    fun `toDomain should correctly map UserDto to User domain model`() {
        // Given: A sample UserDto object
        val userDto = UserDto(
            id = 1,
            name = "Leanne Graham",
            email = "Sincere@april.biz"
        )

        // When: Invoking toDomain() mapper extension function
        val domainUser = userDto.toDomain()

        // Then: The mapped User domain object properties should match the DTO
        assertEquals(userDto.id, domainUser.id)
        assertEquals(userDto.name, domainUser.name)
        assertEquals(userDto.email, domainUser.email)
    }

    @Test
    fun `toDomain should map list of UserDto objects correctly`() {
        // Given: A list of UserDto objects
        val dtoList = listOf(
            UserDto(id = 1, name = "User 1", email = "user1@test.com"),
            UserDto(id = 2, name = "User 2", email = "user2@test.com")
        )

        // When: Mapping each item in list using toDomain()
        val domainList = dtoList.map { it.toDomain() }

        // Then: The list size and item properties must match
        assertEquals(2, domainList.size)
        assertEquals(1, domainList[0].id)
        assertEquals("User 1", domainList[0].name)
        assertEquals("user1@test.com", domainList[0].email)
        assertEquals(2, domainList[1].id)
        assertEquals("User 2", domainList[1].name)
        assertEquals("user2@test.com", domainList[1].email)
    }
}
