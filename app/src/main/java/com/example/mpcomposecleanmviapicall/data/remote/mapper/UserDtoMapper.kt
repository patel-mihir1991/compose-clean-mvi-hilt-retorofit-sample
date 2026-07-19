package com.example.mpcomposecleanmviapicall.data.remote.mapper

import com.example.mpcomposecleanmviapicall.data.remote.dto.UserDto
import com.example.mpcomposecleanmviapicall.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        email = email
    )
}