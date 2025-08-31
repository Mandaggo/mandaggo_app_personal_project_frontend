package com.example.mandaggo_app_personal_project.ui.study

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.mandaggo_app_personal_project.R
import com.example.mandaggo_app_personal_project.databinding.FragmentPracticeBinding
import com.example.mandaggo_app_personal_project.model.ApiResponse
import com.example.mandaggo_app_personal_project.model.ContentResponse
import com.example.mandaggo_app_personal_project.model.PracticeItem
import com.example.mandaggo_app_personal_project.model.Category
import com.example.mandaggo_app_personal_project.network.ApiClient
import com.example.mandaggo_app_personal_project.ui.practice.PracticeAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PracticeFragment : Fragment() {

    private var _binding: FragmentPracticeBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: PracticeAdapter
    private val api by lazy { ApiClient.getContentApi(requireContext()) }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPracticeBinding.inflate(inflater, container, false)

        // ✅ 2열 카드형 RecyclerView + 클릭 리스너 연결
        adapter = PracticeAdapter(emptyList()) { content ->
            val practiceItem = content.toPracticeItem()

            // 👉 bundle에 넣어서 AnalysisFragment로 이동
            val bundle = Bundle().apply {
                putParcelable("practiceItem", practiceItem)
            }
            findNavController().navigate(R.id.analysisFragment, bundle)
        }

        binding.recyclerPractice.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recyclerPractice.adapter = adapter

        loadAllPractices()
        setupChipListener()

        return binding.root
    }

    private fun setupChipListener() {
        binding.chipGroupPractice.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.chip_all -> loadAllPractices()
                R.id.chip_music -> loadCategoryPractices(2)
                R.id.chip_exercise -> loadCategoryPractices(3)
                R.id.chip_craft -> loadCategoryPractices(4)
                R.id.chip_reading -> loadCategoryPractices(5)
                R.id.chip_art -> loadCategoryPractices(6)
                R.id.chip_leisure -> loadCategoryPractices(7)
            }
        }
    }

    /** ✅ 전체 연습 조회 */
    private fun loadAllPractices() {
        api.getPracticeContents().enqueue(object : Callback<ApiResponse<List<ContentResponse>>> {
            override fun onResponse(
                call: Call<ApiResponse<List<ContentResponse>>>,
                response: Response<ApiResponse<List<ContentResponse>>>
            ) {
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.isSuccess == true) {
                        adapter.updateList(body.result ?: emptyList())
                    } else {
                        Log.e("PracticeFragment", "API 실패: ${body?.message}")
                    }
                }
            }

            override fun onFailure(call: Call<ApiResponse<List<ContentResponse>>>, t: Throwable) {
                Log.e("PracticeFragment", "전체 연습 조회 실패", t)
            }
        })
    }

    /** ✅ 카테고리별 연습 조회 */
    private fun loadCategoryPractices(categoryId: Long) {
        api.getContentsByCategory(categoryId, "PRACTICE")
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
                            Log.e("PracticeFragment", "API 실패: ${body?.message}")
                        }
                    }
                }

                override fun onFailure(
                    call: Call<ApiResponse<List<ContentResponse>>>,
                    t: Throwable
                ) {
                    Log.e("PracticeFragment", "카테고리 연습 조회 실패", t)
                }
            })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

/** ✅ ContentResponse → PracticeItem 변환 */
fun ContentResponse.toPracticeItem(): PracticeItem {
    return PracticeItem(
        id = this.id,
        title = this.title,
        category = Category.fromName(this.type),
        thumbnailRes = R.drawable.thumbnail_piano
    )
}
