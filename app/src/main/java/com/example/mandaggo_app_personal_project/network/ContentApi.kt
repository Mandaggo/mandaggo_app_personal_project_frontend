package com.example.mandaggo_app_personal_project.network

import com.example.mandaggo_app_personal_project.model.ApiResponse
import com.example.mandaggo_app_personal_project.model.ContentResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.*

interface ContentApi {

    // ✅ 전체 콘텐츠 조회
    @GET("api/contents/all")
    fun getAllContents(): Call<ApiResponse<List<ContentResponse>>>

    // ✅ 영상 콘텐츠 전체 조회
    @GET("api/contents/videos")
    fun getVideoContents(): Call<ApiResponse<List<ContentResponse>>>

    // ✅ 연습 콘텐츠 전체 조회
    @GET("api/contents/practices")
    fun getPracticeContents(): Call<ApiResponse<List<ContentResponse>>>

    // ✅ 카테고리별 콘텐츠 조회 (type = VIDEO / PRACTICE)
    @GET("api/contents")
    fun getContentsByCategory(
        @Query("categoryId") categoryId: Long,
        @Query("type") type: String
    ): Call<ApiResponse<List<ContentResponse>>>

    // ✅ 콘텐츠 상세 조회
    @GET("api/contents/{id}")
    fun getContentDetail(@Path("id") id: Long): Call<ApiResponse<ContentResponse>>

    // ✅ 콘텐츠 업로드 (JSON + 파일 업로드)
    @Multipart
    @POST("api/contents")
    fun uploadContent(
        @Part("data") data: RequestBody,          // JSON RequestBody
        @Part file: MultipartBody.Part?,          // 영상 파일
        @Part thumbnail: MultipartBody.Part?      // 썸네일 이미지
    ): Call<ApiResponse<ContentResponse>>

    // ✅ 콘텐츠 삭제
    @DELETE("api/contents/{id}")
    fun deleteContent(@Path("id") id: Long): Call<ApiResponse<Void>>
}
