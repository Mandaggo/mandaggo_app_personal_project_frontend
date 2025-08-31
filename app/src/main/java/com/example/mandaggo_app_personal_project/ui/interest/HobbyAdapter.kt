package com.example.mandaggo_app_personal_project.ui.interest

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mandaggo_app_personal_project.databinding.ItemHobbyBinding
import com.example.mandaggo_app_personal_project.model.Hobby
import com.example.mandaggo_app_personal_project.R

class HobbyAdapter(
    private val items: List<Hobby>
) : RecyclerView.Adapter<HobbyAdapter.HobbyViewHolder>() {

    // ViewHolder 내부 클래스
    inner class HobbyViewHolder(private val binding: ItemHobbyBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Hobby) {
            binding.tvHobbyName.text = item.name
            binding.imgHobby.setImageResource(item.iconRes)

            // 선택 여부에 따라 배경 변경
            if (item.isSelected) {
                binding.hobbyCircle.setBackgroundResource(R.drawable.bg_circle_selected)
            } else {
                binding.hobbyCircle.setBackgroundResource(R.drawable.bg_circle_gray)
            }

            // 클릭 이벤트 → 선택/해제 토글
            binding.root.setOnClickListener {
                item.isSelected = !item.isSelected
                notifyItemChanged(adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HobbyViewHolder {
        val binding = ItemHobbyBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HobbyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HobbyViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    // 선택된 취미만 반환
    fun getSelectedItems(): List<Hobby> = items.filter { it.isSelected }
}
