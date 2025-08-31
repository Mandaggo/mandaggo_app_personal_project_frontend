package com.example.mandaggo_app_personal_project.model

data class SignupResponse(
    val isSuccess: Boolean,
    val code: String,
    val message: String,
    val result: Result
) {
    data class Result(
        val username: String,
        val nickname: String
    )
}
