package com.okru.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.okru.app.databinding.ItemOkrBinding
import com.okru.app.model.Okr

class OkrAdapter(private val okrs: List<Okr>) : RecyclerView.Adapter<OkrAdapter.OkrViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OkrViewHolder {
        val binding = ItemOkrBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OkrViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OkrViewHolder, position: Int) {
        val okr = okrs[position]
        holder.bind(okr)
    }

    override fun getItemCount() = okrs.size

    class OkrViewHolder(private val binding: ItemOkrBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(okr: Okr) {
            binding.okrTitle.text = okr.title
            binding.okrDescription.text = okr.description
            binding.okrCategoryChip.text = okr.category

            binding.root.setOnClickListener {
                val isVisible = binding.keyResultsRecyclerview.visibility == View.VISIBLE
                binding.keyResultsRecyclerview.visibility = if (isVisible) View.GONE else View.VISIBLE
                binding.failureModeLabel.visibility = if (isVisible) View.GONE else View.VISIBLE
                binding.failureModeText.visibility = if (isVisible) View.GONE else View.VISIBLE
            }

            binding.failureModeText.text = okr.failureMode

            // Setup nested RecyclerView for KeyResults
            okr.keyResults?.let {
                val keyResultAdapter = KeyResultAdapter(it)
                binding.keyResultsRecyclerview.apply {
                    layoutManager = LinearLayoutManager(itemView.context)
                    adapter = keyResultAdapter
                }
            }
        }
    }
}
