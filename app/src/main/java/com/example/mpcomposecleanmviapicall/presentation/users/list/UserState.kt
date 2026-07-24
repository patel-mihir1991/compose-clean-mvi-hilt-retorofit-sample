package com.example.mpcomposecleanmviapicall.presentation.users.list

import com.example.mpcomposecleanmviapicall.domain.model.User

sealed class UserState {
    data object Loading : UserState()
    data class Success(val userList: List<User>) : UserState()
    data class Error(val message: String) : UserState()
}