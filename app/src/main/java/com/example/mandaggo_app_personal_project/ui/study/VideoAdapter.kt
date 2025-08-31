package com.example.mandaggo_app_personal_project.ui.study

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mandaggo_app_personal_project.R
import com.example.mandaggo_app_personal_project.databinding.ItemStudyVideoBinding
import com.example.mandaggo_app_personal_project.model.ContentResponse

class VideoAdapter(private var items: List<ContentResponse>) :
    RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    inner class VideoViewHolder(val binding: ItemStudyVideoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val binding = ItemStudyVideoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VideoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        val item = items[position]

        // 제목/채널/메타 정보
        holder.binding.tvTitle.text = item.title
        holder.binding.tvUploader.text = item.uploaderNickname
        holder.binding.tvMeta.text = "${item.viewCount}회 · ${item.createdAt.take(10)}"

        // ✅ 썸네일 Glide 로드 (ContentResponse 보정 메서드 활용)
        val thumbnailUrl = item.getFullThumbnailUrl()
        if (!thumbnailUrl.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load(thumbnailUrl)
                .placeholder(R.drawable.ic_placeholder) // 로딩 중 기본 이미지
                .error(R.drawable.ic_error)             // 실패 시 대체 이미지
                .into(holder.binding.imgThumbnail)
            Log.d("GlideURL", thumbnailUrl)
        } else {
            // 썸네일 없으면 기본 아이콘
            holder.binding.imgThumbnail.setImageResource(R.drawable.mission_book)
        }
    }

    override fun getItemCount(): Int = items.size

    // ✅ 외부에서 리스트 갱신할 때 호출
    fun updateList(newItems: List<ContentResponse>) {
        items = newItems
        notifyDataSetChanged()
    }
}
