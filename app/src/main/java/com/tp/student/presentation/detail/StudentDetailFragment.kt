package com.tp.student.presentation.detail

import androidx.fragment.app.activityViewModels
import by.kirich1409.viewbindingdelegate.viewBinding
import com.tp.student.R
import com.tp.student.base.BaseFragment
import com.tp.student.databinding.FragmentStudentDetailBinding
import com.tp.student.presentation.list.StudentViewModel
import com.tp.student.presentation.mvi.StudentEffect
import com.tp.student.presentation.mvi.StudentIntent
import com.tp.student.presentation.mvi.StudentState
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class StudentDetailFragment : BaseFragment<FragmentStudentDetailBinding, StudentState, StudentIntent, StudentEffect, StudentViewModel>(
	R.layout.fragment_student_detail
) {
	override val binding by viewBinding(FragmentStudentDetailBinding::bind)
	override val viewModel: StudentViewModel by activityViewModels()

	override fun render(state: StudentState) {
		state.selectedStudent?.let {
			binding.tvDetailName.text = "Họ Tên: ${it.name}"
			binding.tvDetailAge.text = "Tuổi: ${it.age}"
			binding.tvDetailClass.text = "Lớp: ${it.className}"
		}
	}

	override fun handlerEffect(effect: StudentEffect) {
		// Màn detail có thể không cần xử lý effect nào cả
	}
}