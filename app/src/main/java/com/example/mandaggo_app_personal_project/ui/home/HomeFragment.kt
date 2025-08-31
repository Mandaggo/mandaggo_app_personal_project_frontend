package com.example.mandaggo_app_personal_project.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mandaggo_app_personal_project.databinding.FragmentHomeBinding
import com.example.mandaggo_app_personal_project.model.AnalysisResultDto
import com.example.mandaggo_app_personal_project.model.ApiResponse
import com.example.mandaggo_app_personal_project.model.MissionDto
import com.example.mandaggo_app_personal_project.model.MissionResponse
import com.example.mandaggo_app_personal_project.network.ApiClient
import com.example.mandaggo_app_personal_project.network.AnalysisApi
import com.example.mandaggo_app_personal_project.network.MissionApi
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var missionApi: MissionApi
    private lateinit var analysisApi: AnalysisApi

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        // ✅ Retrofit API 초기화
        missionApi = ApiClient.getMissionApi(requireContext())
        analysisApi = ApiClient.getAnalysisApi(requireContext())

        // ✅ 데이터 불러오기
        loadMissions()
        loadMyAnalysis()

        return binding.root
    }

    /** 오늘의 미션 불러오기 (전체 미션을 그대로 표시) */
    private fun loadMissions() {
        missionApi.getAllMissions().enqueue(object : Callback<MissionResponse<List<MissionDto>>> {
            override fun onResponse(
                call: Call<MissionResponse<List<MissionDto>>>,
                response: Response<MissionResponse<List<MissionDto>>>
            ) {
                if (response.isSuccessful) {
                    val wrapper = response.body()
                    val missions = wrapper?.result ?: emptyList()

                    // ✅ RecyclerView 어댑터 연결
                    val adapter = MissionAdapter(missions)
                    binding.recyclerMission.layoutManager =
                        LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
                    binding.recyclerMission.adapter = adapter

                } else {
                    Toast.makeText(
                        requireContext(),
                        "미션 로드 실패: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<MissionResponse<List<MissionDto>>>, t: Throwable) {
                Toast.makeText(
                    requireContext(),
                    "미션 API 오류: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }



    /** AI 피드백 요약 불러오기 */
    private fun loadMyAnalysis() {
        analysisApi.getMyAnalysis().enqueue(object : Callback<ApiResponse<List<AnalysisResultDto>>> {
            override fun onResponse(
                call: Call<ApiResponse<List<AnalysisResultDto>>>,
                response: Response<ApiResponse<List<AnalysisResultDto>>>
            ) {
                if (response.isSuccessful) {
                    val wrapper = response.body()
                    val list = wrapper?.result ?: emptyList()

                    if (list.isNotEmpty()) {
                        val latest = list.last() // ✅ 가장 최근 피드백
                        binding.tvFeedbackTitle.text = latest.type.uppercase()
                        binding.tvFeedbackScore.text = "${latest.score}점"
                        binding.feedbackProgress.progress = latest.score
                        binding.tvFeedbackDesc.text = latest.summary
                        binding.tvFeedbackDate.text = "최근" // TODO: 서버 timestamp 있으면 포맷팅
                    } else {
                        binding.tvFeedbackTitle.text = "최근 기록 없음"
                        binding.tvFeedbackScore.text = "-"
                        binding.feedbackProgress.progress = 0
                        binding.tvFeedbackDesc.text = "아직 AI 분석 기록이 없어요."
                        binding.tvFeedbackDate.text = ""
                    }
                } else {
                    Toast.makeText(requireContext(), "AI 피드백 불러오기 실패", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(
                call: Call<ApiResponse<List<AnalysisResultDto>>>,
                t: Throwable
            ) {
                Toast.makeText(requireContext(), "AI 피드백 API 오류: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
