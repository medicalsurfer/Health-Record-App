package com.example.myhealthrecord

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myhealthrecord.databinding.ItemRecordBinding
import java.text.SimpleDateFormat
import java.util.Locale

class RecordsAdapter(private val onDeleteClick: (String) -> Unit) :
    ListAdapter<HealthRecord, RecordsAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecordBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemRecordBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(record: HealthRecord) {
            binding.recordTitle.text = record.title
            val dateFormat = SimpleDateFormat("MMM d, yyyy", Locale.US)
            binding.recordSubtitle.text = "${dateFormat.format(record.date)}${if (record.doctor != null) " • ${record.doctor}" else ""}"
            
            if (record.value != null) {
                binding.recordValue.visibility = android.view.View.VISIBLE
                binding.recordValue.text = record.value
            } else {
                binding.recordValue.visibility = android.view.View.GONE
            }

            val context = binding.root.context
            
            when (record.category.uppercase()) {
                "VITAL" -> {
                    binding.typeIconContainer.setCardBackgroundColor(ContextCompat.getColor(context, R.color.teal_100))
                    binding.typeIcon.setImageResource(R.drawable.ic_heart)
                    binding.typeIcon.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.teal_600))
                    binding.recordValue.setTextColor(ContextCompat.getColor(context, R.color.teal_600))
                }
                "LAB" -> {
                    binding.typeIconContainer.setCardBackgroundColor(ContextCompat.getColor(context, R.color.amber_100))
                    binding.typeIcon.setImageResource(R.drawable.ic_document)
                    binding.typeIcon.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.amber_600))
                    binding.recordValue.setTextColor(ContextCompat.getColor(context, R.color.amber_600))
                }
                "VISIT" -> {
                    binding.typeIconContainer.setCardBackgroundColor(ContextCompat.getColor(context, R.color.violet_100))
                    binding.typeIcon.setImageResource(R.drawable.ic_home)
                    binding.typeIcon.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.violet_600))
                    binding.recordValue.setTextColor(ContextCompat.getColor(context, R.color.violet_600))
                }
                else -> {
                    binding.typeIconContainer.setCardBackgroundColor(ContextCompat.getColor(context, R.color.slate_100))
                    binding.typeIcon.setImageResource(R.drawable.ic_document)
                    binding.typeIcon.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.slate_600))
                    binding.recordValue.setTextColor(ContextCompat.getColor(context, R.color.slate_600))
                }
            }

            binding.deleteButton.setOnClickListener { onDeleteClick(record.id) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<HealthRecord>() {
        override fun areItemsTheSame(oldItem: HealthRecord, newItem: HealthRecord): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: HealthRecord, newItem: HealthRecord): Boolean =
            oldItem == newItem
    }
}
