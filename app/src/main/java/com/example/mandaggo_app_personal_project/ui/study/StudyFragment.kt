package com.example.mandaggo_app_personal_project.ui.study

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.mandaggo_app_personal_project.databinding.FragmentStudyBinding
import com.google.android.material.tabs.TabLayoutMediator

class StudyFragment : Fragment() {

    private var _binding: FragmentStudyBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ViewPager2 + Adapter 연결
        val adapter = StudyPagerAdapter(this)
        binding.viewPager.adapter = adapter

        // TabLayout과 ViewPager2 연결
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "영상보기"
                1 -> "연습하기"
                else -> ""
            }
        }.attach()

        // ✅ 업로드 버튼 클릭
        binding.ivUpload.setOnClickListener {
            // 예: 업로드 화면 이동 (UploadActivity or UploadFragment)
            Toast.makeText(requireContext(), "업로드 버튼 클릭!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
