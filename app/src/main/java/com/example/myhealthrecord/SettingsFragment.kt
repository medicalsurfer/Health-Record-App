package com.example.myhealthrecord

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myhealthrecord.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPreferences = requireActivity().getSharedPreferences("settings", Context.MODE_PRIVATE)
        
        // Update Profile UI with saved data
        updateProfileUI(sharedPreferences)

        // Navigate to Edit Profile
        binding.profileCard.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_editProfileFragment)
        }

        // Notification Settings
        val isNotificationsEnabled = sharedPreferences.getBoolean("notifications_enabled", true)
        binding.notificationsSwitch.isChecked = isNotificationsEnabled
        binding.notificationsSwitch.setOnCheckedChangeListener { _, isChecked ->
            sharedPreferences.edit().putBoolean("notifications_enabled", isChecked).apply()
            val message = if (isChecked) "Notifications turned on" else "Notifications turned off"
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }

        // Dark Mode Settings
        val isDarkMode = sharedPreferences.getBoolean("dark_mode", false)
        binding.darkModeSwitch.isChecked = isDarkMode
        binding.darkModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            sharedPreferences.edit().putBoolean("dark_mode", isChecked).apply()
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        // Account Management Actions
        binding.btnChangePassword.setOnClickListener {
            Toast.makeText(context, "Change Password feature coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.btnDeleteAccount.setOnClickListener {
            Toast.makeText(context, "Delete Account feature coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        binding.signOutButton.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_loginFragment)
        }
    }

    private fun updateProfileUI(sharedPreferences: android.content.SharedPreferences) {
        val name = sharedPreferences.getString("user_name", "John Doe") ?: "John Doe"
        val email = sharedPreferences.getString("user_email", "john@example.com") ?: "john@example.com"
        
        binding.profileName.text = name
        binding.profileEmail.text = email
        
        // Update initials
        val initials = name.split(" ")
            .filter { it.isNotEmpty() }
            .take(2)
            .map { it[0].uppercaseChar() }
            .joinToString("")
        
        binding.profileInitials.text = if (initials.isNotEmpty()) initials else "?"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
