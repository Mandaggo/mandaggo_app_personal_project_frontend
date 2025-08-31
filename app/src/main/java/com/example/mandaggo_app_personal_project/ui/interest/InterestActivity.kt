package com.example.mandaggo_app_personal_project.ui.interest

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.mandaggo_app_personal_project.R
import com.example.mandaggo_app_personal_project.databinding.ActivityInterestBinding
import com.example.mandaggo_app_personal_project.model.Hobby

class InterestActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInterestBinding
    private lateinit var adapter: HobbyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInterestBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 더미 취미 데이터
        val hobbies = listOf(
            Hobby("피아노", R.drawable.ic_hobby_piano),
            Hobby("수영", R.drawable.ic_hobby_swim),
            Hobby("농구", R.drawable.ic_hobby_basketball),
            Hobby("헬스", R.drawable.ic_hobby_fitness),
            Hobby("그림", R.drawable.ic_hobby_paint),
            Hobby("뜨개질", R.drawable.ic_hobby_knit),
            Hobby("독서", R.drawable.ic_hobby_book),
            Hobby("요가", R.drawable.ic_hobby_yoga),
            Hobby("골프",R.drawable.ic_hobby_golf)
        )

        // Adapter & RecyclerView 연결
        adapter = HobbyAdapter(hobbies)
        binding.recyclerHobbies.layoutManager = GridLayoutManager(this, 4) // 4칸 그리드
        binding.recyclerHobbies.adapter = adapter

        // 완료 버튼 → 선택된 취미 확인
        binding.btnDone.setOnClickListener {
            val selected = adapter.getSelectedItems()
            if (selected.isEmpty()) {
                Toast.makeText(this, "최소 1개 이상 취미를 선택해주세요", Toast.LENGTH_SHORT).show()
            } else {
                val names = selected.joinToString { it.name }
                Toast.makeText(this, "선택된 취미: $names", Toast.LENGTH_SHORT).show()
                // TODO: 서버 API로 전송 → MainActivity 이동
            }
        }
    }
}
