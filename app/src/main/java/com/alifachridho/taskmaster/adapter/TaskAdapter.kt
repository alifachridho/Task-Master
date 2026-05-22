package com.alifachridho.taskmaster.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.alifachridho.taskmaster.R
import com.alifachridho.taskmaster.databinding.ItemTaskBinding
import com.alifachridho.taskmaster.model.Priority
import com.alifachridho.taskmaster.model.Task
import java.text.SimpleDateFormat
import java.util.*

class TaskAdapter(
    private val onDeleteClick: (Task) -> Unit,
    private val onCompleteClick: (Task) -> Unit,
    private val onEditClick: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TaskViewHolder(private val binding: ItemTaskBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(task: Task) {
            binding.apply {
                titleTextView.text = task.title
                descriptionTextView.text = task.description
                dueDateTextView.text = "Due: ${dateFormat.format(Date(task.dueDate))}"
                categoryTextView.text = "Category: ${task.category}"
                priorityTextView.text = "Priority: ${task.priority}"

                // Set priority color
                val priorityColor = when (Priority.valueOf(task.priority)) {
                    Priority.HIGH -> R.color.priority_high
                    Priority.MEDIUM -> R.color.priority_medium
                    Priority.LOW -> R.color.priority_low
                }
                priorityTextView.setTextColor(ContextCompat.getColor(binding.root.context, priorityColor))

                // Update checkbox status
                completeCheckBox.isChecked = task.isCompleted
                completeCheckBox.setOnClickListener {
                    onCompleteClick(task)
                }

                // Edit button
                editButton.setOnClickListener {
                    onEditClick(task)
                }

                // Delete button
                deleteButton.setOnClickListener {
                    onDeleteClick(task)
                }
            }
        }
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem == newItem
        }
    }
}
