package com.tp.student.presentation.list

import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import by.kirich1409.viewbindingdelegate.viewBinding
import com.tp.student.R
import com.tp.student.base.BaseFragment
import com.tp.student.databinding.FragmentStudentListBinding
import com.tp.student.presentation.detail.StudentDetailFragment
import com.tp.student.presentation.mvi.StudentEffect
import com.tp.student.presentation.mvi.StudentIntent
import com.tp.student.presentation.mvi.StudentState
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class StudentListFragment :
	BaseFragment<FragmentStudentListBinding, StudentState, StudentIntent, StudentEffect, StudentViewModel>(
		R.layout.fragment_student_list
	) {
	override val binding by viewBinding(FragmentStudentListBinding::bind)
	override val viewModel: StudentViewModel by activityViewModels() // Dùng chung VM với Activity

	private var studentAdapter: StudentAdapter? = null

	override fun initView() {
		super.initView()
		studentAdapter = StudentAdapter { student ->
			sendIntent(StudentIntent.SelectStudent(student))
		}

		binding.rvStudents.apply {
			layoutManager = LinearLayoutManager(context)
			adapter = studentAdapter
		}

		// Gọi API lần đầu
		if (viewModel.uiState.value.students.isEmpty()) {
			sendIntent(StudentIntent.FetchStudents)
		}
	}

	override fun onDestroyView() {
		// Gỡ bỏ liên kết giữa RecyclerView và Adapter cũ
		binding.rvStudents.adapter = null
		// Giải phóng Adapter để Garbage Collector dọn dẹp
		studentAdapter = null
		super.onDestroyView()
	}

	override fun render(state: StudentState) {
		binding.progressBar.isVisible = state.isLoading
		studentAdapter?.submitList(state.students)
	}

	override fun handlerEffect(effect: StudentEffect) {
		when (effect) {
			is StudentEffect.ShowToast -> Toast.makeText(
				context,
				effect.message,
				Toast.LENGTH_SHORT
			).show()

			is StudentEffect.List.NavigateToDetail -> {
				val currentFrag = parentFragmentManager.findFragmentByTag("StudentDetailFragment")

				if (currentFrag == null) {
					parentFragmentManager.beginTransaction()
						.add(R.id.fragmentContainer, StudentDetailFragment(), "StudentDetailFragment")
						.addToBackStack(null) // Quản lý backstack chuẩn
						.commit()
				}
			}

			is StudentEffect.TrackEvent -> {
				// Gọi hàm track() đã được định nghĩa ở Base để đẩy sang AnalyticsManager
				trackEvent(effect.event)
			}

			else -> {} // Bỏ qua an toàn các effect của màn Detail
		}
	}

}