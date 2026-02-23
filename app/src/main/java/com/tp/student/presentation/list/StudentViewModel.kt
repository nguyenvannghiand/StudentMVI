package com.tp.student.presentation.list

import androidx.lifecycle.viewModelScope
import com.tp.student.analytics.AnalyticsEvent
import com.tp.student.base.BaseViewModel
import com.tp.student.base.Resource
import com.tp.student.presentation.mvi.StudentEffect
import com.tp.student.presentation.mvi.StudentIntent
import com.tp.student.presentation.mvi.StudentState
import com.tp.student.usecase.GetStudentsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class StudentViewModel @Inject constructor(
	private val getStudentsUseCase: GetStudentsUseCase
) : BaseViewModel<StudentState, StudentIntent, StudentEffect>() {
	override fun createInitialState(): StudentState = StudentState()


	override fun handleIntent(intent: StudentIntent) {
		when (intent) {
			is StudentIntent.FetchStudents -> fetchStudents()
			is StudentIntent.SelectStudent -> {
				// 1. Cập nhật State để lưu học sinh được chọn
				setState { copy(selectedStudent = intent.student) }
				// 2. Phát Effect để điều hướng
				setEffect { StudentEffect.List.NavigateToDetail }

				// 3. Phát Effect để Tracking với ID của học sinh
				setEffect {
					StudentEffect.TrackEvent(
						AnalyticsEvent.Student.ClickDetail(intent.student.id)
					)
				}
			}

			is StudentIntent.Detail.InitDetail -> {
				setEffect {
					StudentEffect.TrackEvent(AnalyticsEvent.Student.OpenDetail)
				}
			}

			// Xử lý khi nhận được Intent đóng màn hình từ Detail
			is StudentIntent.Detail.CloseDetail -> { // Cần thêm CloseScreen vào StudentIntent.Detail nếu chưa có
				setEffect { StudentEffect.TrackEvent(AnalyticsEvent.Student.CloseDetail) }
			}
		}
	}

	private fun fetchStudents() {
		getStudentsUseCase.invoke().onEach { result ->
			when (result) {
				is Resource.Loading -> setState { copy(isLoading = true) }
				is Resource.Success -> setState { copy(students = result.data, isLoading = false) }
				is Resource.Error -> {
					setState { copy(isLoading = false) }
					setEffect { StudentEffect.ShowToast(result.message) }
				}
			}
		}.launchIn(viewModelScope)
	}
}