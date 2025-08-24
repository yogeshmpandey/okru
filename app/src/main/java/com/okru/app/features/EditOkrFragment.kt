package com.okru.app.features

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.okru.app.adapter.EditKeyResultAdapter
import com.okru.app.databinding.FragmentEditOkrBinding
import com.okru.app.model.KeyResult
import com.okru.app.model.Okr

class EditOkrFragment : Fragment() {

    private var _binding: FragmentEditOkrBinding? = null
    private val binding get() = _binding!!

    private lateinit var database: FirebaseDatabase
    private lateinit var auth: FirebaseAuth

    private val keyResultsList = mutableListOf<KeyResult>()
    private lateinit var adapter: EditKeyResultAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditOkrBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        database = FirebaseDatabase.getInstance()
        auth = FirebaseAuth.getInstance()

        setupRecyclerView()

        binding.addKeyResultButton.setOnClickListener {
            keyResultsList.add(KeyResult("", "", emptyList()))
            adapter.notifyItemInserted(keyResultsList.size - 1)
        }

        binding.saveOkrButton.setOnClickListener {
            saveOkr()
        }
    }

    private fun setupRecyclerView() {
        adapter = EditKeyResultAdapter(keyResultsList) { position ->
            keyResultsList.removeAt(position)
            adapter.notifyItemRemoved(position)
        }
        binding.editKeyResultsRecyclerview.adapter = adapter
    }

    private fun saveOkr() {
        val title = binding.editOkrTitle.text.toString().trim()
        if (title.isEmpty()) {
            Toast.makeText(context, "Title cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }

        val newOkr = Okr(
            // ID should be handled properly, maybe by getting the count of existing OKRs
            id = System.currentTimeMillis().toInt(),
            title = title,
            description = binding.editOkrDescription.text.toString().trim(),
            failureMode = binding.editOkrFailureMode.text.toString().trim(),
            category = "Work", // Category selection should be implemented
            keyResults = keyResultsList
        )

        val userId = auth.currentUser?.uid ?: return
        val year = "Y2024" // Should be dynamic
        val quarter = "Q3" // Should be dynamic
        val okrRef = database.getReference("prod/okrs/$userId/$year/$quarter").push()

        okrRef.setValue(newOkr)
            .addOnSuccessListener {
                Toast.makeText(context, "OKR Saved", Toast.LENGTH_SHORT).show()
                findNavController().popBackStack()
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to save OKR: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
