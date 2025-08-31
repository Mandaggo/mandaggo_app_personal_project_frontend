package com.example.mandaggo_app_personal_project.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AnalysisResultDto(
    val type: String,       // "text", "image", "video"
    val score: Int,
    val summary: String,
    val details: List<String>,
    val rawResult: String?  // 원본 JSON (파싱 실패 대비)
) : Parcelable
