package com.alifachridho.taskmaster.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.lifecycleScope
import com.alifachridho.taskmaster.R
import com.alifachridho.taskmaster.databinding.BottomSheetSettingsBinding
import com.alifachridho.taskmaster.preferences.PreferencesManager
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.launch

class SettingsBottomSheet : BottomSheetDialogFragment() {

    private var _binding: BottomSheetSettingsBinding? = null
    private val binding get() = _binding!!
    private lateinit var preferencesManager: PreferencesManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetSettingsBinding.inflate(inflater, container, false)
        preferencesManager = PreferencesManager(requireContext())
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUI()
        setupListeners()
    }

    private fun setupUI() {
        lifecycleScope.launch {
            preferencesManager.darkModeFlow.collect { isDarkMode ->
                binding.darkModeSwitch.isChecked = isDarkMode
            }
        }

        lifecycleScope.launch {
            preferencesManager.languageFlow.collect { language ->
                when (language) {
                    "id" -> binding.languageRadioGroup.check(R.id.radio_indonesian)
                    "en" -> binding.languageRadioGroup.check(R.id.radio_english)
                }
            }
        }
    }

    private fun setupListeners() {
        binding.darkModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch {
                preferencesManager.setDarkMode(isChecked)
                val mode = if (isChecked) {
                    AppCompatDelegate.MODE_NIGHT_YES
                } else {
                    AppCompatDelegate.MODE_NIGHT_NO
                }
                AppCompatDelegate.setDefaultNightMode(mode)
            }
        }

        binding.languageRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            val language = when (checkedId) {
                R.id.radio_indonesian -> "id"
                R.id.radio_english -> "en"
                else -> "en"
            }
            lifecycleScope.launch {
                preferencesManager.setLanguage(language)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
