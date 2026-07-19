package com.example.mpcomposecleanmviapicall.data.remote.api

import com.example.mpcomposecleanmviapicall.data.remote.dto.UserDto
import retrofit2.http.GET

interface UserApi {

    @GET("users")
    suspend fun getUsers(): List<UserDto>
}