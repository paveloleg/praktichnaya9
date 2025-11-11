package com.example.praktichnaya9.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.praktichnaya9.data.TaskDatabase
import com.example.praktichnaya9.databinding.FragmentTasksBinding
import com.example.praktichnaya9.viewmodel.TasksViewModel
import com.example.praktichnaya9.viewmodel.TasksViewModelFactory
import kotlinx.coroutines.launch

class TasksFragment : Fragment() {

    private var _binding: FragmentTasksBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: TasksViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTasksBinding.inflate(inflater, container, false)
        val view = binding.root

        val application = requireNotNull(this.activity).application
        val dao = TaskDatabase.getInstance(application).taskDao()
        val viewModelFactory = TasksViewModelFactory(dao)
        viewModel = ViewModelProvider(this, viewModelFactory)[TasksViewModel::class.java]

        val adapter = TaskItemAdapter { task, isChecked ->
            viewModelScope.launch {
                dao.update(task.copy(isComplete = isChecked))
            }
        }

        binding.tasksList.adapter = adapter
        binding.tasksList.layoutManager = GridLayoutManager(context, 2)

        binding.buttonSave.setOnClickListener {
            val name = binding.editTaskName.text.toString()
            viewModel.addTask(name)
            binding.editTaskName.text.clear()
        }

        binding.editSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                viewModel.setSearchQuery(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        binding.buttonComplete.setOnClickListener {
            val name = binding.editSearch.text.toString()
            if (name.isNotBlank()) {
                viewModel.completeTaskByName(name)
            }
        }

        viewModel.searchResults.observe(viewLifecycleOwner) { tasks ->
            tasks?.let { adapter.data = it }
        }

        return view
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}