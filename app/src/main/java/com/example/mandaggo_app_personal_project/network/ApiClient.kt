package com.example.mandaggo_app_personal_project.network

import android.content.Context
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val BASE_URL = "http://10.0.2.2:8080/" // Emulator -> Localhost

    private fun getRetrofit(context: Context): Retrofit {
        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(context)) // ✅ JWT 자동 추가
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // ✅ AI 분석 API
    fun getAnalysisApi(context: Context): AnalysisApi {
        return getRetrofit(context).create(AnalysisApi::class.java)
    }

    // ✅ 사용자 로그인/회원가입 API
    fun getAuthApi(context: Context): AuthApi {
        return getRetrofit(context).create(AuthApi::class.java)
    }

    // ✅ 미션 API
    fun getMissionApi(context: Context): MissionApi {
        return getRetrofit(context).create(MissionApi::class.java)
    }

    // ✅ 콘텐츠 API
    fun getContentApi(context: Context): ContentApi {
        return getRetrofit(context).create(ContentApi::class.java)
    }


}
