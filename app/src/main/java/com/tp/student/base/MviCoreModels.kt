package com.tp.student.base

data class Student(val id: Int, val name: String, val age: Int, val className: String)

sealed class Resource<out T>{
	object Loading: Resource<Nothing>()
	data class Success<out T>(val data: T) : Resource<T>()
	data class Error(val message: String) : Resource<Nothing>()
}
