package com.tp.student.presentation.mvi

import com.tp.student.analytics.AnalyticsEvent
import com.tp.student.base.Student
import com.tp.student.base.UiEffect
import com.tp.student.base.UiIntent
import com.tp.student.base.UiState

data class StudentState(
	val students: List<Student> = emptyList(),
	val selectedStudent: Student? = null,
	val isLoading: Boolean = false
) : UiState

sealed class StudentIntent : UiIntent {
	object FetchStudents : StudentIntent()
	data class SelectStudent(val student: Student) : StudentIntent()

	// Nhóm Intent dành riêng cho màn Detail
	sealed class Detail : StudentIntent() {
		object InitDetail : Detail() // Thông báo màn detail đã mở
		object CloseDetail: Detail()
	}
}

sealed class StudentEffect : UiEffect {
	data class ShowToast(val message: String) : StudentEffect()
	data class TrackEvent(val event: AnalyticsEvent): StudentEffect()

	// Nhóm chỉ dành cho màn hình Danh sách
	sealed class List : StudentEffect() {
		object NavigateToDetail : List()
	}

	// Nhóm chỉ dành cho màn hình Chi tiết (nếu có sau này)
	sealed class Detail : StudentEffect() {
		object CloseScreen : Detail()
	}
}