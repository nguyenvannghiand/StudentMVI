package com.tp.student.di

import com.tp.student.repository.StudentRepository
import com.tp.student.repository.StudentRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
	@Binds
	@Singleton
	abstract fun bindStudentRepository(
		studentRepositoryImpl: StudentRepositoryImpl
	): StudentRepository
}