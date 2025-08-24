package com.okru.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.okru.app.databinding.ItemUserBinding
import com.okru.app.model.User
// import com.bumptech.glide.Glide // Example image loading library

class UserAdapter(
    private val users: List<User>,
    private val followingSet: Set<String>,
    private val onUserClick: (User) -> Unit,
    private val onFollowClick: (User, Boolean) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding, onUserClick, onFollowClick)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        val isFollowing = followingSet.contains(user.uid)
        holder.bind(user, isFollowing)
    }

    override fun getItemCount() = users.size

    class UserViewHolder(
        private val binding: ItemUserBinding,
        private val onUserClick: (User) -> Unit,
        private val onFollowClick: (User, Boolean) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: User, isFollowing: Boolean) {
            binding.userName.text = user.name

            // In a real app, you'd use an image loading library like Glide or Coil
            // Glide.with(itemView.context).load(user.photoURL).circleCrop().into(binding.userAvatar)
            binding.userAvatar.setImageResource(android.R.drawable.sym_def_app_icon) // Placeholder

            binding.followButton.text = if (isFollowing) "Unfollow" else "Follow"

            binding.root.setOnClickListener {
                onUserClick(user)
            }

            binding.followButton.setOnClickListener {
                onFollowClick(user, isFollowing)
            }
        }
    }
}
