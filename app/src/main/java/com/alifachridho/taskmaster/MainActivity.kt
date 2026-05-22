package com.alifachridho.taskmaster

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.alifachridho.taskmaster.adapter.TaskAdapter
import com.alifachridho.taskmaster.database.AppDatabase
import com.alifachridho.taskmaster.databinding.ActivityMainBinding
import com.alifachridho.taskmaster.preferences.PreferencesManager
import com.alifachridho.taskmaster.ui.AddTaskBottomSheet
import com.alifachridho.taskmaster.ui.SettingsBottomSheet
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: AppDatabase
    private lateinit var taskAdapter: TaskAdapter
    private lateinit var preferencesManager: PreferencesManager

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        // Handle permission result
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getDatabase(this)
        preferencesManager = PreferencesManager(this)

        setupDarkMode()
        setupToolbar()
        setupRecyclerView()
        setupFAB()
        requestNotificationPermission()
        loadTasks()
    }

    private fun setupDarkMode() {
        lifecycleScope.launch {
            preferencesManager.darkModeFlow.collect { isDarkMode ->
                val mode = if (isDarkMode) {
                    AppCompatDelegate.MODE_NIGHT_YES
                } else {
                    AppCompatDelegate.MODE_NIGHT_NO
                }
                AppCompatDelegate.setDefaultNightMode(mode)
            }
        }
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Task Master"
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onDeleteClick = { task ->
                deleteTask(task)
            },
            onCompleteClick = { task ->
                updateTaskStatus(task)
            },
            onEditClick = { task ->
                showAddTaskDialog(task)
            }
        )
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = taskAdapter
        }
    }

    private fun setupFAB() {
        binding.fab.setOnClickListener {
            showAddTaskDialog()
        }
    }

    private fun showAddTaskDialog(task: com.alifachridho.taskmaster.model.Task? = null) {
        AddTaskBottomSheet(task) { newTask ->
            if (task != null) {
                updateTask(newTask.copy(id = task.id))
            } else {
                addTask(newTask)
            }
        }.show(supportFragmentManager, "AddTaskBottomSheet")
    }

    private fun addTask(task: com.alifachridho.taskmaster.model.Task) {
        lifecycleScope.launch {
            db.taskDao().insertTask(task)
            loadTasks()
            Snackbar.make(binding.root, "Task added successfully", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun updateTask(task: com.alifachridho.taskmaster.model.Task) {
        lifecycleScope.launch {
            db.taskDao().updateTask(task)
            loadTasks()
            Snackbar.make(binding.root, "Task updated", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun updateTaskStatus(task: com.alifachridho.taskmaster.model.Task) {
        lifecycleScope.launch {
            val updatedTask = task.copy(isCompleted = !task.isCompleted)
            db.taskDao().updateTask(updatedTask)
            loadTasks()
        }
    }

    private fun deleteTask(task: com.alifachridho.taskmaster.model.Task) {
        lifecycleScope.launch {
            db.taskDao().deleteTask(task)
            loadTasks()
            Snackbar.make(binding.root, "Task deleted", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun loadTasks() {
        lifecycleScope.launch {
            db.taskDao().getAllTasks().collect { tasks ->
                taskAdapter.submitList(tasks)
                if (tasks.isEmpty()) {
                    binding.emptyStateText.text = getString(R.string.no_tasks)
                } else {
                    binding.emptyStateText.text = ""
                }
            }
        }
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                showSettingsDialog()
                true
            }
            R.id.action_delete_all -> {
                confirmDeleteAllTasks()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun showSettingsDialog() {
        SettingsBottomSheet().show(supportFragmentManager, "SettingsBottomSheet")
    }

    private fun confirmDeleteAllTasks() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.delete_all_tasks)
            .setMessage(R.string.confirm_delete_all)
            .setPositiveButton(R.string.yes) { _, _ ->
                deleteAllTasks()
            }
            .setNegativeButton(R.string.no, null)
            .show()
    }

    private fun deleteAllTasks() {
        lifecycleScope.launch {
            db.taskDao().deleteAllTasks()
            loadTasks()
            Snackbar.make(binding.root, "All tasks deleted", Snackbar.LENGTH_SHORT).show()
        }
    }
}
