package com.tp.student.repository

import com.tp.student.base.Student
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import javax.inject.Inject

class StudentRepositoryImpl @Inject constructor() : StudentRepository {
	override suspend fun getStudents(): List<Student> = withContext(Dispatchers.IO) {
		delay(1500) // gia lap call api
		listOf(
			Student(1, "Nguyễn Văn A", 16, "10A1"),
			Student(2, "Trần Thị B", 17, "11B2"),
			Student(3, "Lê Văn D", 18, "12C3"),
			Student(4, "Lê Văn E", 18, "12C3"),
			Student(5, "Lê Văn F", 18, "12C3")
		)
	}
}