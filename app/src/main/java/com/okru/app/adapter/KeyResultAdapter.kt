package com.okru.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.okru.app.R
import com.okru.app.databinding.ItemKeyResultBinding
import com.okru.app.model.KeyResult

class KeyResultAdapter(private val keyResults: List<KeyResult>) :
    RecyclerView.Adapter<KeyResultAdapter.KeyResultViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KeyResultViewHolder {
        val binding =
            ItemKeyResultBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return KeyResultViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KeyResultViewHolder, position: Int) {
        val keyResult = keyResults[position]
        holder.bind(keyResult)
    }

    override fun getItemCount() = keyResults.size

    class KeyResultViewHolder(private val binding: ItemKeyResultBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(keyResult: KeyResult) {
            binding.keyResultText.text = keyResult.result
            binding.keyResultMetricChip.text = "System Metric: ${keyResult.metric}"

            // Dynamically add progress bubbles
            binding.progressBubblesLayout.removeAllViews()
            keyResult.progress?.forEachIndexed { index, progressValue ->
                val bubbleContainer = LayoutInflater.from(itemView.context)
                    .inflate(R.layout.item_progress_bubble, binding.progressBubblesLayout, false)

                val weekLabel = bubbleContainer.findViewById<TextView>(R.id.week_label)
                val bubble = bubbleContainer.findViewById<ImageView>(R.id.progress_bubble)

                weekLabel.text = "W${index + 1}"
                val color = when (progressValue) {
                    1 -> R.color.progress_red
                    2 -> R.color.progress_yellow
                    3 -> R.color.progress_green
                    else -> R.color.progress_gray
                }
                bubble.setColorFilter(ContextCompat.getColor(itemView.context, color))

                binding.progressBubblesLayout.addView(bubbleContainer)
            }
        }
    }
}
