package com.example.mandaggo_app_personal_project.network

import com.example.mandaggo_app_personal_project.model.ApiResponse
import com.example.mandaggo_app_personal_project.model.AnalysisResultDto
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.*

interface AnalysisApi {

    /** ✅ 텍스트 분석 */
    @POST("api/analysis/text")
    fun analyzeText(
        @Body body: Map<String, String>
    ): Call<ApiResponse<AnalysisResultDto>>

    /** ✅ 이미지 분석 */
    @Multipart
    @POST("api/analysis/image")
    fun analyzeImage(
        @Part file: MultipartBody.Part,
        @Part("description") description: RequestBody
    ): Call<ApiResponse<AnalysisResultDto>>

    /** ✅ 영상 분석 */
    @Multipart
    @POST("api/analysis/video")
    fun analyzeVideo(
        @Part file: MultipartBody.Part,
        @Part("description") description: RequestBody
    ): Call<ApiResponse<AnalysisResultDto>>

    /** ✅ 내 최근 AI 피드백 조회 */
    @GET("api/analysis/me")
    fun getMyAnalysis(): Call<ApiResponse<List<AnalysisResultDto>>>
}
