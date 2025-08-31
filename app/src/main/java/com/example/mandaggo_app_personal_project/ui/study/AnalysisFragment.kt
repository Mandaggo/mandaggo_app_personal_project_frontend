package com.example.mandaggo_app_personal_project.ui.study

import android.Manifest
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mandaggo_app_personal_project.R
import com.example.mandaggo_app_personal_project.databinding.FragmentAnalysisBinding
import com.example.mandaggo_app_personal_project.model.Category
import com.example.mandaggo_app_personal_project.model.PracticeItem

class AnalysisFragment : Fragment() {

    private var _binding: FragmentAnalysisBinding? = null
    private val binding get() = _binding!!

    private var selectedUri: Uri? = null
    private var practiceItem: PracticeItem? = null   // ✅ bundle로 받은 객체 저장

    /** 갤러리에서 사진/영상 선택 */
    private val pickMedia = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedUri = it
            binding.includeUploadMedia.btnUpload.setImageURI(it) // 미리보기
            validateInputs()
        }
    }

    /** 권한 요청 런처 */
    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            val granted = permissions.any { it.value }
            if (!granted) {
                Toast.makeText(requireContext(), "갤러리 접근 권한이 필요합니다.", Toast.LENGTH_SHORT).show()
            } else {
                pickMedia.launch("*/*")
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnalysisBinding.inflate(inflater, container, false)

        // ✅ bundle에서 practiceItem 받기
        practiceItem = arguments?.getParcelable("practiceItem")

        practiceItem?.let { item ->
            setupPracticeContent(item)
            setupReferenceVideo(item)
            setupUploadSection(item)
        }

        // ✅ 버튼 초기 상태
        setAnalyzeButtonEnabled(false)

        // ✅ 버튼 클릭 → bundle 전달
        binding.btnAnalyze.setOnClickListener {
            if (!binding.btnAnalyze.isEnabled || practiceItem == null) return@setOnClickListener

            val bundle = Bundle().apply {
                when (practiceItem!!.category) {
                    Category.READING -> {
                        putString("category", "text")
                        putString("title", binding.includeUploadText.etTitle.text.toString())
                        putString("description", binding.includeUploadText.etDescription.text.toString())
                    }
                    Category.CRAFT, Category.ART, Category.LEISURE -> {
                        putString("category", "image")
                        putString("description", binding.includeUploadMedia.etDescription.text.toString())
                        putString("uri", selectedUri?.toString())
                    }
                    Category.MUSIC, Category.EXERCISE -> {
                        putString("category", "video")
                        putString("description", binding.includeUploadMedia.etDescription.text.toString())
                        putString("uri", selectedUri?.toString())
                    }
                }
            }

            findNavController().navigate(R.id.analysisLoadingFragment, bundle)
        }

        return binding.root
    }

    /** 연습 콘텐츠 바인딩 */
    private fun setupPracticeContent(practiceItem: PracticeItem) {
        val card = binding.includePracticeContent
        card.tvPracticeTitle.text = practiceItem.title
        card.tvPracticeDesc.text = when (practiceItem.category) {
            Category.MUSIC     -> "음악 연습 콘텐츠"
            Category.EXERCISE  -> "운동 연습 콘텐츠"
            Category.CRAFT     -> "공예 연습 콘텐츠"
            Category.READING   -> "독서/학습 콘텐츠"
            Category.ART       -> "예술/창작 콘텐츠"
            Category.LEISURE   -> "여가/문화 콘텐츠"
        }
    }

    /** 모범 영상 바인딩 */
    private fun setupReferenceVideo(practiceItem: PracticeItem) {
        val ref = binding.includeReferenceVideo
        ref.tvReferenceTitle.text = "모범 영상 - ${practiceItem.title}"
        ref.tvReferenceMeta.text = "조회수 · 업로드일"
        ref.tvReferenceChannel.text = "채널명"
    }

    /** 업로드 UI 표시 + 입력 검증 */
    private fun setupUploadSection(practiceItem: PracticeItem) {
        binding.includeUploadMedia.root.visibility = View.GONE
        binding.includeUploadText.root.visibility = View.GONE
        binding.includeUploadLeisure.root.visibility = View.GONE

        when (practiceItem.category) {
            Category.MUSIC, Category.EXERCISE, Category.CRAFT, Category.ART -> {
                val ui = binding.includeUploadMedia
                ui.root.visibility = View.VISIBLE
                ui.btnUpload.setOnClickListener { checkAndRequestPermissions() }
                ui.etDescription.addTextChangedListener { validateInputs() }
            }
            Category.READING -> {
                val ui = binding.includeUploadText
                ui.root.visibility = View.VISIBLE
                ui.etTitle.addTextChangedListener { validateInputs() }
                ui.etDescription.addTextChangedListener { validateInputs() }
            }
            Category.LEISURE -> {
                binding.includeUploadLeisure.root.visibility = View.VISIBLE
            }
        }
    }

    /** 버튼 활성화 색상 */
    private fun setAnalyzeButtonEnabled(enabled: Boolean) {
        binding.btnAnalyze.isEnabled = enabled
        binding.btnAnalyze.setBackgroundColor(
            if (enabled) android.graphics.Color.parseColor("#ED7732")
            else android.graphics.Color.parseColor("#BDBDBD")
        )
    }

    /** 입력 검증 */
    private fun validateInputs() {
        val item = practiceItem ?: return
        var valid = false

        when (item.category) {
            Category.READING -> {
                val title = binding.includeUploadText.etTitle.text.toString()
                val desc = binding.includeUploadText.etDescription.text.toString()
                valid = title.isNotBlank() && desc.isNotBlank()
            }
            Category.CRAFT, Category.ART, Category.LEISURE -> {
                val desc = binding.includeUploadMedia.etDescription.text.toString()
                valid = selectedUri != null && desc.isNotBlank()
            }
            Category.MUSIC, Category.EXERCISE -> {
                val desc = binding.includeUploadMedia.etDescription.text.toString()
                valid = selectedUri != null && desc.isNotBlank()
            }
        }

        setAnalyzeButtonEnabled(valid)
    }

    /** 권한 체크 */
    private fun checkAndRequestPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.READ_MEDIA_IMAGES,
                    Manifest.permission.READ_MEDIA_VIDEO
                )
            )
        } else {
            requestPermissionLauncher.launch(
                arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
