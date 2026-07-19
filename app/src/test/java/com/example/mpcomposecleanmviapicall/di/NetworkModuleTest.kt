package com.example.mpcomposecleanmviapicall.di

import com.example.mpcomposecleanmviapicall.data.remote.api.UserApi
import com.example.mpcomposecleanmviapicall.data.repository.UserRepositoryImpl
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit test suite for Hilt DI module [NetworkModule].
 *
 * Verifies that provider methods return valid configured instances of Retrofit, UserApi, and UserRepository.
 */
class NetworkModuleTest {

    @Test
    fun `provideRetrofit should construct and return configured Retrofit instance`() {
        // Given/When: Executing NetworkModule.provideRetrofit()
        val retrofit = NetworkModule.provideRetrofit()

        // Then: Retrofit instance should be non-null with the expected base URL
        assertNotNull(retrofit)
        assertEquals("https://jsonplaceholder.typicode.com/", retrofit.baseUrl().toString())
    }

    @Test
    fun `provideApi should create UserApi instance from Retrofit`() {
        // Given: Configured Retrofit instance
        val retrofit = NetworkModule.provideRetrofit()

        // When: Executing NetworkModule.provideApi
        val userApi = NetworkModule.provideApi(retrofit)

        // Then: Resulting UserApi instance should not be null
        assertNotNull(userApi)
    }

    @Test
    fun `provideRepository should return instance of UserRepositoryImpl`() {
        // Given: Mocked UserApi instance
        val mockUserApi = mockk<UserApi>()

        // When: Executing NetworkModule.provideRepository
        val repository = NetworkModule.provideRepository(mockUserApi)

        // Then: Repository instance must be non-null and an instance of UserRepositoryImpl
        assertNotNull(repository)
        assertTrue(repository is UserRepositoryImpl)
    }
}
