package com.example.myhealthrecord

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myhealthrecord.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HealthViewModel by activityViewModels()
    private lateinit var adapter: RecordsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Profile Greeting
        val sharedPreferences = requireActivity().getSharedPreferences("settings", Context.MODE_PRIVATE)
        val name = sharedPreferences.getString("user_name", "John Doe") ?: "John Doe"
        binding.welcomeText.text = "Welcome back, ${name.split(" ").firstOrNull() ?: name}"

        // Setup RecyclerView
        adapter = RecordsAdapter { id ->
            viewModel.deleteRecord(id)
        }
        binding.recordsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recordsRecyclerView.adapter = adapter

        // Observe Records
        viewModel.records.observe(viewLifecycleOwner) { records ->
            // Sort records by date descending (newest first)
            val sortedRecords = records.sortedByDescending { it.date }
            adapter.submitList(sortedRecords)
            
            // Handle Empty State
            binding.emptyState.visibility = if (records.isEmpty()) View.VISIBLE else View.GONE
            binding.recordsRecyclerView.visibility = if (records.isEmpty()) View.GONE else View.VISIBLE
            
            updateStats(records)
        }

        // Action Buttons
        binding.settingsButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_settingsFragment)
        }

        binding.viewReportBtn.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_reportFragment)
        }
    }

    private fun updateStats(records: List<HealthRecord>) {
        binding.totalRecords.text = records.size.toString()
        binding.vitalCount.text = records.count { it.category.uppercase() == "VITAL" }.toString()
        binding.labCount.text = records.count { it.category.uppercase() == "LAB" }.toString()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
