package com.example.praktichnaya9.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.praktichnaya9.data.Task
import com.example.praktichnaya9.databinding.TaskItemBinding

class TaskItemAdapter(
    private val onCompleteChanged: (Task, Boolean) -> Unit
) : RecyclerView.Adapter<TaskItemAdapter.TaskViewHolder>() {

    var data = listOf<Task>()
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    class TaskViewHolder(private val binding: TaskItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(task: Task, onCompleteChanged: (Task, Boolean) -> Unit) {
            binding.textTaskName.text = task.name
            binding.checkBoxDone.isChecked = task.isComplete

            binding.checkBoxDone.setOnCheckedChangeListener { _, isChecked ->
                onCompleteChanged(task.copy(isComplete = isChecked), isChecked)
            }
        }

        companion object {
            fun inflateFrom(parent: ViewGroup): TaskViewHolder {
                val binding = TaskItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                return TaskViewHolder(binding)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        return TaskViewHolder.inflateFrom(parent)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(data[position], onCompleteChanged)
    }

    override fun getItemCount() = data.size
}