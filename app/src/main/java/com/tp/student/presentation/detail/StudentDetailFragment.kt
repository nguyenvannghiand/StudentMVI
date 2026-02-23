package com.tp.student.presentation.detail

import androidx.activity.addCallback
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


	override fun initView() {
		super.initView()
		// Gửi Intent thông báo màn hình đã được khởi tạo
		viewModel.postIntent(StudentIntent.Detail.InitDetail)

		requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner) {
			// 1. Gửi Intent yêu cầu tracking đóng màn hình
			viewModel.postIntent(StudentIntent.Detail.CloseDetail)

			// 2. Thực hiện back như bình thường
			isEnabled = false // Tắt callback này để nút back hoạt động tự nhiên
			requireActivity().onBackPressedDispatcher.onBackPressed()
		}
	}

	override fun render(state: StudentState) {
		state.selectedStudent?.let {
			binding.tvDetailName.text = "Họ Tên: ${it.name}"
			binding.tvDetailAge.text = "Tuổi: ${it.age}"
			binding.tvDetailClass.text = "Lớp: ${it.className}"
		}
	}

	override fun handlerEffect(effect: StudentEffect) {
		when (effect) {
			is StudentEffect.TrackEvent -> trackEvent(effect.event)
			is StudentEffect.ShowToast -> { /* Xử lý toast nếu cần */ }
			// Hoàn toàn không cần quan tâm StudentEffect.List.NavigateToDetail nữa
			else -> {}
		}
	}
}