package com.example.mandaggo_app_personal_project.network

import com.example.mandaggo_app_personal_project.model.LoginRequest
import com.example.mandaggo_app_personal_project.model.LoginResponse
import com.example.mandaggo_app_personal_project.model.SignupRequest
import com.example.mandaggo_app_personal_project.model.SignupResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    // 로그인
    @POST("login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    // 회원가입
    @POST("join")
    fun signup(@Body request: SignupRequest): Call<SignupResponse>
}
