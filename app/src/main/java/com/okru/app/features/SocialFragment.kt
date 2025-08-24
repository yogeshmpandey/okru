package com.okru.app.features

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.okru.app.adapter.UserAdapter
import com.okru.app.databinding.FragmentSocialBinding
import com.okru.app.model.User

class SocialFragment : Fragment() {

    private val TAG = "SocialFragment"

    private var _binding: FragmentSocialBinding? = null
    private val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    private val allUsers = mutableListOf<User>()
    private var followingSet = mutableSetOf<String>()
    private val followers = mutableListOf<User>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSocialBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        fetchAllUsers()
        fetchFollowing()
        // fetchFollowers() is called within fetchAllUsers to ensure user data is available
    }

    private fun setupRecyclerViews() {
        // All Users
        binding.allUsersRecyclerview.adapter = UserAdapter(allUsers, followingSet, ::onUserClick, ::onFollowClick)

        // Following
        val followingUsers = allUsers.filter { followingSet.contains(it.uid) }
        binding.followingRecyclerview.adapter = UserAdapter(followingUsers, followingSet, ::onUserClick, ::onFollowClick)

        // Followers
        binding.followersRecyclerview.adapter = UserAdapter(followers, followingSet, ::onUserClick, ::onFollowClick)
    }

    private fun fetchAllUsers() {
        database.getReference("prod/users").addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                allUsers.clear()
                snapshot.children.mapNotNullTo(allUsers) { it.getValue(User::class.java) }
                Log.d(TAG, "Fetched ${allUsers.size} users.")
                fetchFollowers() // Now that we have all users, we can determine followers
                setupRecyclerViews()
            }
            override fun onCancelled(error: DatabaseError) {
                Log.w(TAG, "Failed to read all users.", error.toException())
            }
        })
    }

    private fun fetchFollowing() {
        val userId = auth.currentUser?.uid ?: return
        database.getReference("prod/userlist/$userId").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                followingSet.clear()
                snapshot.children.forEach { followingSet.add(it.value.toString()) }
                Log.d(TAG, "Currently following ${followingSet.size} users.")
                setupRecyclerViews()
            }
            override fun onCancelled(error: DatabaseError) {
                 Log.w(TAG, "Failed to read following list.", error.toException())
            }
        })
    }

    private fun fetchFollowers() {
        val myUserId = auth.currentUser?.uid ?: return
        followers.clear()
        database.getReference("prod/userlist").addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                snapshot.children.forEach { userListSnapshot ->
                    // Check if this user is following me
                    if (userListSnapshot.children.any { it.value == myUserId }) {
                        allUsers.find { it.uid == userListSnapshot.key }?.let { followers.add(it) }
                    }
                }
                Log.d(TAG, "Found ${followers.size} followers.")
                setupRecyclerViews()
            }
            override fun onCancelled(error: DatabaseError) {
                Log.w(TAG, "Failed to fetch followers.", error.toException())
            }
        })
    }

    private fun onUserClick(user: User) {
        // TODO: Navigate to user's OKR fragment, passing user.uid
        Log.d(TAG, "Clicked on user: ${user.name}")
    }

    private fun onFollowClick(user: User, isFollowing: Boolean) {
        val myUid = auth.currentUser?.uid ?: return
        val theirUid = user.uid ?: return
        val followingRef = database.getReference("prod/userlist/$myUid")

        if (isFollowing) {
            // Unfollow
            followingRef.orderByValue().equalTo(theirUid).addListenerForSingleValueEvent(object: ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    snapshot.children.forEach { it.ref.removeValue() }
                }
                override fun onCancelled(error: DatabaseError) {}
            })
        } else {
            // Follow
            followingRef.push().setValue(theirUid)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
