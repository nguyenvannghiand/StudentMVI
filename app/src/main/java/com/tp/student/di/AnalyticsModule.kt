package com.tp.student.di

import com.tp.student.analytics.AnalyticsManager
import com.tp.student.analytics.AnalyticsManagerImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AnalyticsModule {
    @Binds
    @Singleton
    abstract fun bindAnalyticsManager(analyticsManagerImpl: AnalyticsManagerImpl): AnalyticsManager
}