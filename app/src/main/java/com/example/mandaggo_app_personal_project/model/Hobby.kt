package com.example.mandaggo_app_personal_project.model

// 취미 데이터 클래스
data class Hobby(
    val name: String,
    val iconRes: Int,
    var isSelected: Boolean = false
)

