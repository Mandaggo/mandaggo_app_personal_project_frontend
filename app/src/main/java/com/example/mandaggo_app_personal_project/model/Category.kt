// src/main/java/com/example/mandaggo_app_personal_project/model/Category.kt
package com.example.mandaggo_app_personal_project.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
enum class Category : Parcelable {
    MUSIC,
    EXERCISE,
    CRAFT,
    READING,
    ART,
    LEISURE;

    companion object {
        /** 서버에서 내려오는 문자열(type/categoryName) → Category 변환 */
        fun fromName(name: String): Category {
            return when (name.uppercase()) {
                "MUSIC" -> MUSIC
                "EXERCISE" -> EXERCISE
                "CRAFT" -> CRAFT
                "READING" -> READING
                "ART" -> ART
                "LEISURE" -> LEISURE
                else -> READING // ✅ 기본값 (서버 값이 예상 밖일 경우 안전하게 처리)
            }
        }
    }
}
