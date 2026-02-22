package com.tp.student.presentation.list

import androidx.lifecycle.viewModelScope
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
				setState { copy(selectedStudent = intent.student) }
				setEffect { StudentEffect.NavigateToDetail }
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