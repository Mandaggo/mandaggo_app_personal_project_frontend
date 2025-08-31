// model/StudyItems.kt
package com.example.mandaggo_app_personal_project.model

import android.os.Parcelable
import com.example.mandaggo_app_personal_project.R
import kotlinx.parcelize.Parcelize

@Parcelize
data class VideoItem(
    val thumbnailRes: Int,
    val title: String,
    val channel: String,
    val meta: String,
    val category: Category
) : Parcelable

@Parcelize
data class PracticeItem(
    val id: Long,                       // ✅ 서버 Content id
    val title: String,
    val category: Category,
    val thumbnailRes: Int = R.drawable.thumbnail_piano // ✅ fallback 기본값
) : Parcelable
