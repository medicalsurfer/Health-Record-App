package com.example.myhealthrecord

import android.app.DatePickerDialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myhealthrecord.databinding.FragmentAddRecordBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class AddRecordFragment : Fragment() {
    private var _binding: FragmentAddRecordBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HealthViewModel by activityViewModels()
    private var selectedDate = Calendar.getInstance()
    private var selectedCategory = "VITAL"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddRecordBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Load default info if exists
        val sharedPreferences = requireActivity().getSharedPreferences("settings", Context.MODE_PRIVATE)
        binding.editPatientName.setText(sharedPreferences.getString("user_name", ""))

        // Setup Date Picker
        updateDateDisplay()
        binding.editRecordDate.setOnClickListener {
            showDatePicker()
        }

        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        // Category Selection
        binding.typeVitalBtn.setOnClickListener { selectCategory("VITAL") }
        binding.typeLabBtn.setOnClickListener { selectCategory("LAB") }
        binding.typeVisitBtn.setOnClickListener { selectCategory("VISIT") }

        binding.saveButton.setOnClickListener {
            val pName = binding.editPatientName.text.toString().trim()
            val pAge = binding.editPatientAge.text.toString().trim()
            val gender = binding.spinnerGender.text.toString()
            val rType = binding.spinnerRecordType.text.toString()
            val value = binding.editRecordValue.text.toString().trim()
            val notes = binding.editNotes.text.toString().trim()

            if (rType.isEmpty()) {
                Toast.makeText(requireContext(), "Please select a record type", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val record = HealthRecord(
                category = selectedCategory,
                type = rType,
                title = rType,
                date = selectedDate.time,
                value = value,
                notes = notes.takeIf { it.isNotBlank() },
                patientName = pName.takeIf { it.isNotBlank() },
                patientAge = pAge.takeIf { it.isNotBlank() },
                patientGender = gender.takeIf { it.isNotBlank() }
            )

            viewModel.addRecord(record)
            Toast.makeText(requireContext(), "Health Record saved!", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }
    }

    private fun selectCategory(category: String) {
        selectedCategory = category
        val context = requireContext()
        
        // Reset all
        binding.typeVitalBtn.apply {
            setCardBackgroundColor(ContextCompat.getColor(context, R.color.white))
            strokeColor = ContextCompat.getColor(context, R.color.slate_200)
            strokeWidth = 1 * resources.displayMetrics.density.toInt()
        }
        binding.typeLabBtn.apply {
            setCardBackgroundColor(ContextCompat.getColor(context, R.color.white))
            strokeColor = ContextCompat.getColor(context, R.color.slate_200)
            strokeWidth = 1 * resources.displayMetrics.density.toInt()
        }
        binding.typeVisitBtn.apply {
            setCardBackgroundColor(ContextCompat.getColor(context, R.color.white))
            strokeColor = ContextCompat.getColor(context, R.color.slate_200)
            strokeWidth = 1 * resources.displayMetrics.density.toInt()
        }

        // Set selected
        when (category) {
            "VITAL" -> binding.typeVitalBtn.apply {
                setCardBackgroundColor(ContextCompat.getColor(context, R.color.teal_50))
                strokeColor = ContextCompat.getColor(context, R.color.teal_500)
                strokeWidth = 2 * resources.displayMetrics.density.toInt()
            }
            "LAB" -> binding.typeLabBtn.apply {
                setCardBackgroundColor(ContextCompat.getColor(context, R.color.teal_50))
                strokeColor = ContextCompat.getColor(context, R.color.teal_500)
                strokeWidth = 2 * resources.displayMetrics.density.toInt()
            }
            "VISIT" -> binding.typeVisitBtn.apply {
                setCardBackgroundColor(ContextCompat.getColor(context, R.color.teal_50))
                strokeColor = ContextCompat.getColor(context, R.color.teal_500)
                strokeWidth = 2 * resources.displayMetrics.density.toInt()
            }
        }
    }

    private fun showDatePicker() {
        DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                selectedDate.set(Calendar.YEAR, year)
                selectedDate.set(Calendar.MONTH, month)
                selectedDate.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                updateDateDisplay()
            },
            selectedDate.get(Calendar.YEAR),
            selectedDate.get(Calendar.MONTH),
            selectedDate.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun updateDateDisplay() {
        val dateFormat = SimpleDateFormat("MMM d, yyyy", Locale.US)
        binding.editRecordDate.setText(dateFormat.format(selectedDate.time))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
