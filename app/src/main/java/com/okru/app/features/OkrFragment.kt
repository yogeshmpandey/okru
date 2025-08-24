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
import com.okru.app.adapter.OkrAdapter
import com.okru.app.databinding.FragmentOkrBinding
import com.okru.app.model.Okr

class OkrFragment : Fragment() {

    private val TAG = "OkrFragment"

    private var _binding: FragmentOkrBinding? = null
    private val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase
    private lateinit var okrAdapter: OkrAdapter
    private val okrList = mutableListOf<Okr>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOkrBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        setupRecyclerView()
        fetchOkrs()

        binding.fabAddOkr.setOnClickListener {
            findNavController().navigate(R.id.action_okrFragment_to_editOkrFragment)
        }
    }

    private fun setupRecyclerView() {
        okrAdapter = OkrAdapter(okrList)
        binding.okrRecyclerview.adapter = okrAdapter
    }

    private fun fetchOkrs() {
        val userId = auth.currentUser?.uid ?: return
        // For simplicity, hardcoding year and quarter. This should be dynamic.
        val year = "Y2024"
        val quarter = "Q3"

        val okrsRef = database.getReference("prod/okrs/$userId/$year/$quarter")

        okrsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                okrList.clear()
                if (snapshot.exists()) {
                    for (okrSnapshot in snapshot.children) {
                        val okr = okrSnapshot.getValue(Okr::class.java)
                        okr?.let { okrList.add(it) }
                    }
                }
                okrAdapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Log.w(TAG, "Failed to read OKRs.", error.toException())
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
