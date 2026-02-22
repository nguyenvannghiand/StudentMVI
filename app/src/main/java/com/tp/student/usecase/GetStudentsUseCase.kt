package com.tp.student.usecase

import com.tp.student.base.Resource
import com.tp.student.base.Student
import com.tp.student.repository.StudentRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetStudentsUseCase @Inject constructor(
	private val repository: StudentRepository
) {
	operator fun invoke(): Flow<Resource<List<Student>>> = flow {
		emit(Resource.Loading)
		try {
			emit(Resource.Success(repository.getStudents()))
		} catch (e: Exception) {
			emit(Resource.Error(e.message ?: "Unknown Error"))
		}
	}.flowOn(Dispatchers.IO)
}