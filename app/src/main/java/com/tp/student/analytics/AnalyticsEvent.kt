package com.tp.student.analytics

sealed interface AnalyticsEvent {
    val name: String
    val params: Map<String, Any>

    // Nhóm sự kiện liên quan đến Người dùng
    sealed class User(override val name: String, override val params: Map<String, Any> = emptyMap()) : AnalyticsEvent {
        data class Login(val method: String) : User("login", mapOf("method" to method))
        data class ViewProfile(val userId: String) : User("view_profile", mapOf("id" to userId))
    }

    // Nhóm sự kiện liên quan đến Học sinh (Feature Student)
    sealed class Student(override val name: String, override val params: Map<String, Any> = emptyMap()) : AnalyticsEvent {
        data class Select(val id: Int) : Student("student_selected", mapOf("student_id" to id))
        object RefreshList : Student("student_list_refreshed")

        data class ClickDetail(val studentId: Int) : Student(
            name = "click_student_detail",
            params = mapOf("id" to studentId)
        )

        object OpenDetail : Student(
            name = "open_detail",
            params = emptyMap()
        )

        // Sự kiện khi đóng màn hình Detail
        object CloseDetail : Student(
            name = "close_student_detail",
            params = emptyMap()
        )
    }

    // Nhóm sự kiện hệ thống/máy chủ
    sealed class System(override val name: String, override val params: Map<String, Any> = emptyMap()) : AnalyticsEvent {
        data class Error(val code: Int, val msg: String) : System("system_error", mapOf("code" to code, "message" to msg))
    }
}