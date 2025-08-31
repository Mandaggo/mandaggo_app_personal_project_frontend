package com.example.mandaggo_app_personal_project.ui.home

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mandaggo_app_personal_project.R
import com.example.mandaggo_app_personal_project.databinding.ItemMissionBinding
import com.example.mandaggo_app_personal_project.model.MissionDto

class MissionAdapter(private val missions: List<MissionDto>) :
    RecyclerView.Adapter<MissionAdapter.MissionViewHolder>() {

    inner class MissionViewHolder(val binding: ItemMissionBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MissionViewHolder {
        val binding = ItemMissionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MissionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MissionViewHolder, position: Int) {
        val mission = missions[position]

        // 제목
        holder.binding.missionTitle.text = mission.title

        // 이미지 (서버에서 URL 내려줄 경우)
        if (!mission.imageUrl.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load("http://10.0.2.2:8080${mission.imageUrl}")
                .into(holder.binding.missionIcon)
            Log.d("GlideURL", "http://10.0.2.2:8080${mission.imageUrl}")

        } else {
            // 기본 아이콘 (예: 책 아이콘)
            holder.binding.missionIcon.setImageResource(R.drawable.mission_book)
        }

        // 닫기 버튼 클릭 이벤트
        holder.binding.btnClose.setOnClickListener {
            // 필요에 따라 미션 제거 로직 추가
        }
    }


    override fun getItemCount() = missions.size
}
