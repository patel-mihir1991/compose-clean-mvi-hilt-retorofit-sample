package com.example.mpcomposecleanmviapicall.presentation.users.list


sealed class UserIntent{
    data object LoadUsers: UserIntent()
}