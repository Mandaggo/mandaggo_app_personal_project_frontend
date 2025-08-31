package com.example.mandaggo_app_personal_project.ui.study

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.mandaggo_app_personal_project.databinding.FragmentAnalysisResultBinding
import com.example.mandaggo_app_personal_project.model.AnalysisResultDto

class AnalysisResultFragment : Fragment() {

    private var _binding: FragmentAnalysisResultBinding? = null
    private val binding get() = _binding!!

    private var result: AnalysisResultDto? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnalysisResultBinding.inflate(inflater, container, false)

        // ✅ arguments에서 데이터 꺼내기
        result = arguments?.getParcelable("result")

        if (result != null) {
            bindResult(result!!)
        } else {
            // ✅ 서버에서 값 못 받았을 때 fallback
            binding.tvResultTitle.text = "결과 없음"
            binding.tvResultSubtitle.text = "-"
            binding.tvScore.text = "-"
            binding.progressScore.progress = 0
            binding.tvResultSummary.text = "AI 분석 결과가 없습니다."
            binding.tvFeedbackDetail.text = ""
        }

        return binding.root
    }

    /** ✅ 결과 데이터 바인딩 */
    private fun bindResult(data: AnalysisResultDto) {
        binding.tvResultTitle.text = data.type.uppercase() // 예: TEXT / IMAGE / VIDEO
        binding.tvResultSubtitle.text = "AI 분석 결과"
        binding.tvScore.text = "${data.score}점"
        binding.progressScore.progress = data.score
        binding.tvResultSummary.text = data.summary

        // ✅ details 리스트를 줄바꿈 문자열로 합침
        val detailsText = if (data.details.isNotEmpty()) {
            data.details.joinToString("\n") { "• $it" }
        } else {
            "세부 피드백 없음"
        }
        binding.tvFeedbackDetail.text = detailsText
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
