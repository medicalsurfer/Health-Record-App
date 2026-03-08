package com.example.myhealthrecord

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.myhealthrecord.databinding.FragmentReportBinding
import java.text.SimpleDateFormat
import java.util.Locale

class ReportFragment : Fragment() {
    private var _binding: FragmentReportBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HealthViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        viewModel.records.observe(viewLifecycleOwner) { records ->
            updateReport(records)
        }
    }

    private fun updateReport(records: List<HealthRecord>) {
        val vitals = records.count { it.category.uppercase() == "VITAL" }
        val labs = records.count { it.category.uppercase() == "LAB" }
        val visits = records.count { it.category.uppercase() == "VISIT" }
        
        val maxCount = maxOf(vitals, labs, visits, 1)
        val maxHeightPx = 150 * resources.displayMetrics.density

        binding.barVital.layoutParams.height = maxOf(20, (vitals.toFloat() / maxCount * maxHeightPx).toInt())
        binding.barLab.layoutParams.height = maxOf(20, (labs.toFloat() / maxCount * maxHeightPx).toInt())
        binding.barVisit.layoutParams.height = maxOf(20, (visits.toFloat() / maxCount * maxHeightPx).toInt())
        
        binding.barVital.requestLayout()
        binding.barLab.requestLayout()
        binding.barVisit.requestLayout()

        if (records.isNotEmpty()) {
            val lastRecord = records.maxByOrNull { it.date }
            lastRecord?.let {
                val dateFormat = SimpleDateFormat("MMM d", Locale.US)
                binding.lastUpdateText.text = dateFormat.format(it.date)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
