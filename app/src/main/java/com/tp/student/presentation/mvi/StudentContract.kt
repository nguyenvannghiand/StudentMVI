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
}

sealed class StudentEffect : UiEffect {
	data class ShowToast(val message: String) : StudentEffect()
	object NavigateToDetail : StudentEffect()

	data class TrackEvent(val event: AnalyticsEvent): StudentEffect()
}