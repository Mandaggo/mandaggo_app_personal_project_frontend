package com.example.mandaggo_app_personal_project.ui.study

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.mandaggo_app_personal_project.databinding.FragmentAnalysisLoadingBinding
import com.example.mandaggo_app_personal_project.model.AnalysisResultDto
import com.example.mandaggo_app_personal_project.model.ApiResponse
import com.example.mandaggo_app_personal_project.network.ApiClient
import com.example.mandaggo_app_personal_project.network.AnalysisApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class AnalysisLoadingFragment : Fragment() {

    private var _binding: FragmentAnalysisLoadingBinding? = null
    private val binding get() = _binding!!

    private lateinit var api: AnalysisApi
    private var category: String? = null
    private var title: String? = null
    private var description: String? = null
    private var uri: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        api = ApiClient.getAnalysisApi(requireContext())

        arguments?.let {
            category = it.getString("category")
            title = it.getString("title")
            description = it.getString("description")
            uri = it.getString("uri")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnalysisLoadingBinding.inflate(inflater, container, false)

        // ✅ 화면 진입 시 자동으로 분석 시작
        startAnalysis()

        return binding.root
    }

    private fun startAnalysis() {
        lifecycleScope.launch {
            try {
                var result: AnalysisResultDto? = null

                when (category) {
                    "text" -> {
                        val body = mapOf(
                            "title" to (title ?: ""),
                            "description" to (description ?: "")
                        )
                        val response = withContext(Dispatchers.IO) {
                            api.analyzeText(body).execute()
                        }
                        if (response.isSuccessful) {
                            val apiResponse: ApiResponse<AnalysisResultDto>? = response.body()
                            result = apiResponse?.result
                        }
                    }

                    "image" -> {
                        val file = File(Uri.parse(uri!!).path!!)
                        val filePart = MultipartBody.Part.createFormData(
                            "file",
                            file.name,
                            file.asRequestBody("image/*".toMediaTypeOrNull())
                        )
                        val desc = (description ?: "").toRequestBody("text/plain".toMediaTypeOrNull())

                        val response = withContext(Dispatchers.IO) {
                            api.analyzeImage(filePart, desc).execute()
                        }
                        if (response.isSuccessful) {
                            val apiResponse: ApiResponse<AnalysisResultDto>? = response.body()
                            result = apiResponse?.result
                        }
                    }

                    "video" -> {
                        val file = File(Uri.parse(uri!!).path!!)
                        val filePart = MultipartBody.Part.createFormData(
                            "file",
                            file.name,
                            file.asRequestBody("video/*".toMediaTypeOrNull())
                        )
                        val desc = (description ?: "").toRequestBody("text/plain".toMediaTypeOrNull())

                        val response = withContext(Dispatchers.IO) {
                            api.analyzeVideo(filePart, desc).execute()
                        }
                        if (response.isSuccessful) {
                            val apiResponse: ApiResponse<AnalysisResultDto>? = response.body()
                            result = apiResponse?.result
                        }
                    }
                }

                // ✅ 결과 화면으로 이동
                result?.let {
                    val bundle = Bundle().apply {
                        putParcelable("result", it)
                    }
                    findNavController().navigate(
                        com.example.mandaggo_app_personal_project.R.id.analysisResultFragment,
                        bundle
                    )
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
