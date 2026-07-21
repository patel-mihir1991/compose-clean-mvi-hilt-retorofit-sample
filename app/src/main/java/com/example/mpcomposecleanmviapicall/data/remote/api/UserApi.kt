package com.example.mpcomposecleanmviapicall.data.remote.api

import com.example.mpcomposecleanmviapicall.data.remote.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface UserApi {

    //GET /users
    @GET("users")
    suspend fun getUsers(): List<UserDto>

    //GET /users/10
    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int
    ): UserDto

    //GET /users?page=2
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int
    ): List<UserDto>

    //GET /users?page=2&limit=20&sort=name
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int,
        @Query("limit") limit: Int,
        @Query("sort") sort: String
    ): List<UserDto>

    //POST /users
    /*{
        "name":"Mihir",
        "email":"mihir@gmail.com"
    }
    */
    @POST("users")
    suspend fun addUser(
        @Body request: AddUserRequest
    ): UserDto

    //Authorization: Bearer abc123
    @GET("users")
    suspend fun getUsers(
        @Header("Authorization") token: String
    ): List<UserDto>

}

data class AddUserRequest(
    val name: String,
    val email: String
)