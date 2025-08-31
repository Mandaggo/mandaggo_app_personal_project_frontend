package com.example.mandaggo_app_personal_project.network

import com.example.mandaggo_app_personal_project.model.MissionDto
import com.example.mandaggo_app_personal_project.model.MissionResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface MissionApi {

    // 전체 미션 조회
    @GET("api/missions")
    fun getAllMissions(): Call<MissionResponse<List<MissionDto>>>

    // 단일 미션 조회
    @GET("api/missions/{id}")
    fun getMission(@Path("id") id: Long): Call<MissionResponse<MissionDto>>
}
