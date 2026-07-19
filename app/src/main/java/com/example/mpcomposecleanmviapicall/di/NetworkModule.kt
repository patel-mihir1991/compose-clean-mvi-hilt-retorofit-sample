package com.example.mpcomposecleanmviapicall.di

import com.example.mpcomposecleanmviapicall.data.remote.api.UserApi
import com.example.mpcomposecleanmviapicall.data.repository.UserRepositoryImpl
import com.example.mpcomposecleanmviapicall.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit{
        return Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
    }

    @Provides
    @Singleton
    fun provideApi(
        retrofit: Retrofit
    ): UserApi {
        return retrofit.create(UserApi::class.java)
    }

    @Provides
    @Singleton
    fun provideRepository(
        userApi: UserApi
    ): UserRepository{
        return UserRepositoryImpl(userApi)
    }
}