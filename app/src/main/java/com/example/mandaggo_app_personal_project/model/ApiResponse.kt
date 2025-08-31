// src/main/java/com/example/mandaggo_app_personal_project/model/ApiResponse.kt
package com.example.mandaggo_app_personal_project.model

/**
 * 서버 공통 응답 DTO
 * - 모든 API 응답은 { isSuccess, code, message, result } 구조를 가짐
 * - result 부분은 제네릭으로 처리하여 다양한 타입 대응 가능
 */
data class ApiResponse<T>(
    val isSuccess: Boolean,
    val code: String,
    val message: String,
    val result: T
)
