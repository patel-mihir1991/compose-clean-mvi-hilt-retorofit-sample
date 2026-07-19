package com.example.mpcomposecleanmviapicall.domain.usecase

import com.example.mpcomposecleanmviapicall.domain.model.User
import com.example.mpcomposecleanmviapicall.domain.repository.UserRepository
import javax.inject.Inject

class GetUserUseCase @Inject constructor(private val repository: UserRepository){
    suspend fun getUsers(): List<User>{
        return repository.getUsers()
    }
}