package com.example.mandaggo_app_personal_project.model

// 서버 응답 공통 구조
data class MissionResponse<T>(
    val isSuccess: Boolean,
    val code: String,
    val message: String,
    val result: T
)

// 미션 데이터
data class MissionDto(
    val id: Long,
    val title: String,
    val description: String,
    val categoryName: String?,
    val rewardPoint: Int,
    val imageUrl: String?    // 서버에서 내려준 이미지 경로
)
