package com.alifachridho.taskmaster.ui

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.lifecycle.lifecycleScope
import com.alifachridho.taskmaster.R
import com.alifachridho.taskmaster.databinding.BottomSheetAddTaskBinding
import com.alifachridho.taskmaster.model.Priority
import com.alifachridho.taskmaster.model.RecurrenceType
import com.alifachridho.taskmaster.model.Task
import com.alifachridho.taskmaster.notification.ReminderManager
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class AddTaskBottomSheet(
    private val existingTask: Task? = null,
    private val onTaskSave: (Task) -> Unit
) : BottomSheetDialogFragment() {

    private var _binding: BottomSheetAddTaskBinding? = null
    private val binding get() = _binding!!

    private var selectedDueDate: Long = 0
    private var selectedReminderTime: Long = 0
    private var selectedPriority: Priority = Priority.MEDIUM
    private var selectedRecurrence: RecurrenceType = RecurrenceType.NONE
    private var selectedCategory: String = "General"
    private var selectedTags: MutableList<String> = mutableListOf()

    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetAddTaskBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupSpinners()
        setupUI()
        setupListeners()
    }

    private fun setupSpinners() {
        // Priority spinner
        val priorityAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            Priority.values().map { it.name }
        )
        priorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.prioritySpinner.adapter = priorityAdapter

        // Recurrence spinner
        val recurrenceAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            RecurrenceType.values().map { it.name }
        )
        recurrenceAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.recurrenceSpinner.adapter = recurrenceAdapter
    }

    private fun setupUI() {
        existingTask?.let { task ->
            binding.titleEditText.setText(task.title)
            binding.descriptionEditText.setText(task.description)
            binding.categoryEditText.setText(task.category)
            selectedDueDate = task.dueDate
            selectedReminderTime = task.reminderTime
            selectedPriority = Priority.valueOf(task.priority)
            selectedRecurrence = RecurrenceType.valueOf(task.recurrenceType)
            selectedTags = task.getTagsList().toMutableList()
            binding.tagsEditText.setText(task.tags)
            binding.dueDateButton.text = dateFormat.format(Date(task.dueDate))
            if (task.reminderTime > 0) {
                binding.reminderTimeButton.text = timeFormat.format(Date(task.reminderTime))
            }
            binding.prioritySpinner.setSelection(Priority.values().indexOf(selectedPriority))
            binding.recurrenceSpinner.setSelection(RecurrenceType.values().indexOf(selectedRecurrence))
        }
    }

    private fun setupListeners() {
        binding.dueDateButton.setOnClickListener {
            showDatePicker()
        }

        binding.reminderTimeButton.setOnClickListener {
            showTimePicker()
        }

        binding.saveButton.setOnClickListener {
            saveTask()
        }

        binding.cancelButton.setOnClickListener {
            dismiss()
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        if (selectedDueDate > 0) {
            calendar.timeInMillis = selectedDueDate
        }

        DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                val selectedCalendar = Calendar.getInstance()
                selectedCalendar.set(year, month, dayOfMonth, 23, 59, 59)
                selectedDueDate = selectedCalendar.timeInMillis
                binding.dueDateButton.text = dateFormat.format(Date(selectedDueDate))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun showTimePicker() {
        val calendar = Calendar.getInstance()
        if (selectedReminderTime > 0) {
            calendar.timeInMillis = selectedReminderTime
        }

        TimePickerDialog(
            requireContext(),
            { _, hourOfDay, minute ->
                val today = Calendar.getInstance()
                today.set(Calendar.HOUR_OF_DAY, hourOfDay)
                today.set(Calendar.MINUTE, minute)
                today.set(Calendar.SECOND, 0)
                selectedReminderTime = today.timeInMillis
                binding.reminderTimeButton.text = timeFormat.format(Date(selectedReminderTime))
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            true
        ).show()
    }

    private fun saveTask() {
        val title = binding.titleEditText.text.toString().trim()
        val description = binding.descriptionEditText.text.toString().trim()
        val category = binding.categoryEditText.text.toString().trim().ifEmpty { "General" }
        val tags = binding.tagsEditText.text.toString().trim()

        if (title.isEmpty()) {
            binding.titleEditText.error = "Title cannot be empty"
            return
        }

        if (selectedDueDate <= 0) {
            binding.dueDateButton.error = "Please select a due date"
            return
        }

        selectedPriority = Priority.values()[binding.prioritySpinner.selectedItemPosition]
        selectedRecurrence = RecurrenceType.values()[binding.recurrenceSpinner.selectedItemPosition]

        val task = Task(
            title = title,
            description = description,
            dueDate = selectedDueDate,
            reminderTime = selectedReminderTime,
            category = category,
            priority = selectedPriority.name,
            recurrenceType = selectedRecurrence.name,
            tags = tags
        )

        // Schedule reminder if set
        if (selectedReminderTime > 0) {
            val reminderManager = ReminderManager(requireContext())
            if (selectedRecurrence == RecurrenceType.NONE) {
                reminderManager.scheduleReminder(task)
            } else {
                reminderManager.scheduleRecurringReminder(task)
            }
        }

        onTaskSave(task)
        dismiss()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
