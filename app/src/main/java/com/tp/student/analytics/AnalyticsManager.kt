package com.tp.student.analytics

interface AnalyticsManager {
    fun track(event: AnalyticsEvent)
}