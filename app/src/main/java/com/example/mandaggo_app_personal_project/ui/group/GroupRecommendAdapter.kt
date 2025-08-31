package com.example.mandaggo_app_personal_project.ui.group

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mandaggo_app_personal_project.databinding.ItemGroupRecommendBinding
import com.example.mandaggo_app_personal_project.model.Group

class GroupRecommendAdapter(
    private val groups: List<Group>
) : RecyclerView.Adapter<GroupRecommendAdapter.GroupViewHolder>() {

    inner class GroupViewHolder(val binding: ItemGroupRecommendBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GroupViewHolder {
        val binding = ItemGroupRecommendBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GroupViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GroupViewHolder, position: Int) {
        val group = groups[position]
        holder.binding.groupName.text = group.name
        holder.binding.groupDesc.text = group.desc
        holder.binding.groupMemberCount.text = "${group.memberCount}"
        holder.binding.groupInterest.text = group.interest
        holder.binding.groupActionBtn.text = group.actionText
        holder.binding.groupThumbnail.setImageResource(group.thumbnailRes)
    }

    override fun getItemCount(): Int = groups.size
}
