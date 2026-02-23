package com.tp.student.analytics

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnalyticsManagerImpl @Inject constructor(): AnalyticsManager{
    override fun track(event: AnalyticsEvent) {
        println("AnalyticsLog [${event.name}]: ${event.params}")

        when(event) {
            is AnalyticsEvent.User -> {
                sendToFirebase(event.name, event.params)
                sendToInternalServer(event.name, event.params)
            }

            is AnalyticsEvent.Student -> {
                sendToFirebase(event.name, event.params)
            }
            is AnalyticsEvent.System -> {
                // Chỉ gửi lỗi hệ thống về Crashlytics hoặc Server riêng
                sendToCrashlytics(event.name, event.params)
            }

        }
    }

    private fun sendToFirebase(name: String, params: Map<String, Any>) {
        // logic gọi: firebaseAnalytics.logEvent(name, bundle)
    }

    private fun sendToInternalServer(name: String, params: Map<String, Any>) {
        // logic gọi API của công ty bạn
    }

    private fun sendToCrashlytics(name: String, params: Map<String, Any>) {
        // logic log lỗi phi kỹ thuật
    }

}