package com.okru.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.okru.app.databinding.ItemPomCardBinding
import com.okru.app.model.Pom
import com.okru.app.model.User

class PomAdapter(private val poms: List<Pair<User, Pom>>) :
    RecyclerView.Adapter<PomAdapter.PomViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PomViewHolder {
        val binding =
            ItemPomCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PomViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PomViewHolder, position: Int) {
        val (user, pom) = poms[position]
        holder.bind(user, pom)
    }

    override fun getItemCount() = poms.size

    class PomViewHolder(private val binding: ItemPomCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(user: User, pom: Pom) {
            binding.pomUsername.text = user.name
            binding.pomTask.text = pom.text ?: "No task specified"

            // This is a simplified logic. A real implementation would use a CountDownTimer.
            val timeElapsed = pom.elapsed ?: 0
            val timeRemainingMillis = (25 * 60 * 1000) - timeElapsed
            val minutes = (timeRemainingMillis / 1000) / 60
            val seconds = (timeRemainingMillis / 1000) % 60

            binding.pomTimeRemaining.text = String.format("%02d:%02d", minutes, seconds)
            binding.pomProgressIndicator.progress = (timeElapsed * 100 / (25 * 60 * 1000)).toInt()

            // The pom count would need to be fetched separately or added to the Pom model.
            binding.pomCompletedCount.text = ""
        }
    }
}
