package com.example.myhealthrecord

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myhealthrecord.databinding.FragmentShareBinding

class ShareFragment : Fragment() {
    private var _binding: FragmentShareBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HealthViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentShareBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        binding.cardShareEmail.setOnClickListener {
            shareViaEmail()
        }

        binding.cardGenerateLink.setOnClickListener {
            generateLink()
        }

        binding.cardHealthcareProvider.setOnClickListener {
            shareWithProvider()
        }

        binding.cardExportRecords.setOnClickListener {
            exportRecords()
        }
    }

    private fun shareViaEmail() {
        val recordsCount = viewModel.records.value?.size ?: 0
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "My Health Records Summary")
            putExtra(Intent.EXTRA_TEXT, "Attached is my health report containing $recordsCount records.")
        }
        startActivity(Intent.createChooser(intent, "Share via Email"))
    }

    private fun generateLink() {
        val link = "https://myhealthrecords.example.com/share/${java.util.UUID.randomUUID()}"
        val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Share Link", link)
        clipboard.setPrimaryClip(clip)
        
        Toast.makeText(context, "Temporary access link copied to clipboard", Toast.LENGTH_LONG).show()
    }

    private fun shareWithProvider() {
        Toast.makeText(context, "Direct transfer to healthcare provider initiated", Toast.LENGTH_SHORT).show()
    }

    private fun exportRecords() {
        val recordsCount = viewModel.records.value?.size ?: 0
        if (recordsCount == 0) {
            Toast.makeText(context, "No records to export", Toast.LENGTH_SHORT).show()
            return
        }
        Toast.makeText(context, "Exporting $recordsCount records as PDF...", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
