package com.mramirez.fylmocontrol.network

import retrofit2.http.Body
import retrofit2.http.POST

data class LoginResponse(val token: String)

interface ApiService{
    @POST("api/auth/login")
    suspend fun login(@Body body: Map<String,String>): LoginResponse
}