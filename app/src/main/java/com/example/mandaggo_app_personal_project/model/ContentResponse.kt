package com.example.mandaggo_app_personal_project.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ContentResponse(
    val id: Long,
    val title: String,
    val description: String,
    val fileUrl: String,
    val type: String,              // VIDEO / PRACTICE
    val uploaderNickname: String,
    val createdAt: String,
    val viewCount: Long,
    val thumbnailUrl: String?,
    val categoryId: Long,          // ✅ 추가
    val categoryName: String       // ✅ 추가
) : Parcelable {
    companion object {
        private const val BASE_URL = "http://10.0.2.2:8080"
    }

    // ✅ 썸네일 URL 변환
    fun getFullThumbnailUrl(): String? {
        return if (!thumbnailUrl.isNullOrEmpty() && thumbnailUrl.startsWith("/")) {
            BASE_URL + thumbnailUrl
        } else {
            thumbnailUrl
        }
    }

    // ✅ 파일 URL 변환
    fun getFullFileUrl(): String {
        return if (fileUrl.startsWith("/")) {
            BASE_URL + fileUrl
        } else {
            fileUrl
        }
    }
}
