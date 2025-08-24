package com.okru.app.adapter

import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.okru.app.databinding.ItemEditKeyResultBinding
import com.okru.app.model.KeyResult

class EditKeyResultAdapter(
    private val keyResults: MutableList<KeyResult>,
    private val onRemoveClick: (Int) -> Unit
) : RecyclerView.Adapter<EditKeyResultAdapter.EditKeyResultViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EditKeyResultViewHolder {
        val binding =
            ItemEditKeyResultBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EditKeyResultViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EditKeyResultViewHolder, position: Int) {
        holder.bind(keyResults[position], position)
    }

    override fun getItemCount() = keyResults.size

    inner class EditKeyResultViewHolder(private val binding: ItemEditKeyResultBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.removeKrButton.setOnClickListener {
                if (adapterPosition != RecyclerView.NO_POSITION) {
                    onRemoveClick(adapterPosition)
                }
            }

            binding.editKrText.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (adapterPosition != RecyclerView.NO_POSITION) {
                        keyResults[adapterPosition] = keyResults[adapterPosition].copy(result = s.toString())
                    }
                }
                override fun afterTextChanged(s: Editable?) {}
            })

            binding.editKrMetric.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                     if (adapterPosition != RecyclerView.NO_POSITION) {
                        keyResults[adapterPosition] = keyResults[adapterPosition].copy(metric = s.toString())
                    }
                }
                override fun afterTextChanged(s: Editable?) {}
            })
        }

        fun bind(keyResult: KeyResult, position: Int) {
            binding.editKrText.setText(keyResult.result)
            binding.editKrMetric.setText(keyResult.metric)
        }
    }
}
