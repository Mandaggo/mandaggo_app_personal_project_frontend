package com.example.mandaggo_app_personal_project.ui.study

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mandaggo_app_personal_project.R
import com.example.mandaggo_app_personal_project.databinding.FragmentVideoBinding
import com.example.mandaggo_app_personal_project.model.ApiResponse
import com.example.mandaggo_app_personal_project.model.ContentResponse
import com.example.mandaggo_app_personal_project.network.ApiClient
import com.google.android.material.chip.Chip
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class VideoFragment : Fragment() {

    private var _binding: FragmentVideoBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: VideoAdapter
    private val api by lazy { ApiClient.getContentApi(requireContext()) }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVideoBinding.inflate(inflater, container, false)

        adapter = VideoAdapter(emptyList())
        binding.recyclerVideo.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerVideo.adapter = adapter

        // ✅ 기본: 전체 영상 조회
        loadAllVideos()

        // ✅ Chip 클릭 이벤트
        binding.chipGroupVideo.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.chip_all -> loadAllVideos()
                R.id.chip_music -> loadCategoryVideos(2)
                R.id.chip_exercise -> loadCategoryVideos(3)
                R.id.chip_craft -> loadCategoryVideos(4)
                R.id.chip_reading -> loadCategoryVideos(5)
                R.id.chip_art -> loadCategoryVideos(6)
                R.id.chip_leisure -> loadCategoryVideos(7)
            }
        }

        return binding.root
    }

    /** ✅ 전체 영상 조회 */
    private fun loadAllVideos() {
        api.getVideoContents().enqueue(object : Callback<ApiResponse<List<ContentResponse>>> {
            override fun onResponse(
                call: Call<ApiResponse<List<ContentResponse>>>,
                response: Response<ApiResponse<List<ContentResponse>>>
            ) {
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.isSuccess == true) {
                        adapter.updateList(body.result ?: emptyList())
                    } else {
                        Log.e("VideoFragment", "API 실패: ${body?.message}")
                    }
                }
            }

            override fun onFailure(call: Call<ApiResponse<List<ContentResponse>>>, t: Throwable) {
                Log.e("VideoFragment", "전체 영상 조회 실패", t)
            }
        })
    }

    /** ✅ 카테고리별 영상 조회 */
    private fun loadCategoryVideos(categoryId: Long) {
        api.getContentsByCategory(categoryId, "VIDEO")
            .enqueue(object : Callback<ApiResponse<List<ContentResponse>>> {
                override fun onResponse(
                    call: Call<ApiResponse<List<ContentResponse>>>,
                    response: Response<ApiResponse<List<ContentResponse>>>
                ) {
                    if (response.isSuccessful) {
                        val body = response.body()
                        if (body?.isSuccess == true) {
                            adapter.updateList(body.result ?: emptyList())
                        } else {
                            Log.e("VideoFragment", "API 실패: ${body?.message}")
                        }
                    }
                }

                override fun onFailure(
                    call: Call<ApiResponse<List<ContentResponse>>>,
                    t: Throwable
                ) {
                    Log.e("VideoFragment", "카테고리 영상 조회 실패", t)
                }
            })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
