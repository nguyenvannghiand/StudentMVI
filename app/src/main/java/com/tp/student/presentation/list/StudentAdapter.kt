package com.tp.student.presentation.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.tp.student.base.Student
import com.tp.student.databinding.ItemStudentBinding

class StudentAdapter(
	private val onItemClick: (Student) -> Unit
) : ListAdapter<Student, StudentAdapter.StudentViewHolder>(StudentDiffCallback()) {

	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
		val binding = ItemStudentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
		return StudentViewHolder(binding)
	}

	override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
		holder.bind(getItem(position))
	}

	inner class StudentViewHolder(private val binding: ItemStudentBinding) : RecyclerView.ViewHolder(binding.root) {
		init {
			binding.root.setOnClickListener {
				if (adapterPosition != RecyclerView.NO_POSITION) {
					onItemClick(getItem(adapterPosition))
				}
			}
		}

		fun bind(student: Student) {
			binding.tvName.text = student.name
			binding.tvClass.text = "Lớp: ${student.className}"
		}
	}
}

class StudentDiffCallback : DiffUtil.ItemCallback<Student>() {
	override fun areItemsTheSame(oldItem: Student, newItem: Student) = oldItem.id == newItem.id
	override fun areContentsTheSame(oldItem: Student, newItem: Student) = oldItem == newItem
}