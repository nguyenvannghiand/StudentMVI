package com.tp.student.repository

import com.tp.student.base.Student

interface StudentRepository {
	suspend fun getStudents(): List<Student>
}