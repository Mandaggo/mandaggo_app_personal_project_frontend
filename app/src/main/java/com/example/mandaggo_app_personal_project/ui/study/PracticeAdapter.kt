package com.example.mandaggo_app_personal_project.ui.practice

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mandaggo_app_personal_project.R
import com.example.mandaggo_app_personal_project.databinding.ItemStudyPracticeBinding
import com.example.mandaggo_app_personal_project.model.ContentResponse

class PracticeAdapter(
    private var items: List<ContentResponse>,
    private val onItemClick: (ContentResponse) -> Unit   // 👈 클릭 리스너 추가
) : RecyclerView.Adapter<PracticeAdapter.PracticeViewHolder>() {

    inner class PracticeViewHolder(val binding: ItemStudyPracticeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ContentResponse) {
            // ✅ 제목
            binding.tvPracticeTitle.text = item.title

            // ✅ 라벨
            binding.tvPracticeLabel.text = "연습하기"

            // ✅ 썸네일
            val url = item.getFullThumbnailUrl()
            if (!url.isNullOrEmpty()) {
                Glide.with(binding.root.context)
                    .load(url)
                    .placeholder(R.drawable.ic_placeholder)
                    .error(R.drawable.ic_error)
                    .into(binding.ivPracticeThumbnail)
                Log.d("GlideURL", url)
            } else {
                binding.ivPracticeThumbnail.setImageResource(R.drawable.thumbnail_piano)
            }

            // ✅ 클릭 이벤트
            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PracticeViewHolder {
        val binding = ItemStudyPracticeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PracticeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PracticeViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    fun updateList(newItems: List<ContentResponse>) {
        items = newItems
        notifyDataSetChanged()
    }
}
