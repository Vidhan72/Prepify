package com.prepify.model

import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class User(
    val userId: String = "",
    val username: String = "",
    val email: String = "",
    val profileImage: String = "",
    val role: UserRole = UserRole.STUDENT,
    val isActive: Boolean = false,
    @ServerTimestamp
    val lastActive: Date? = null,
    val studyHourGoal: Int = 0, // in hours per day
    val totalStudyHours: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val isBanned: Boolean = false
)

enum class UserRole {
    STUDENT,
    ADMIN,
    MASTER_ADMIN
}

data class Note(
    val noteId: String = "",
    val userId: String = "",
    val title: String = "",
    val content: String = "",
    val subject: String = "",
    val images: List<String> = emptyList(),
    val isPinned: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

data class Task(
    val taskId: String = "",
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val dueDate: Long = 0,
    val isCompleted: Boolean = false,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val category: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

enum class TaskPriority {
    LOW,
    MEDIUM,
    HIGH,
    URGENT
}

data class StudyEvent(
    val eventId: String = "",
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val startTime: Long = 0,
    val endTime: Long = 0,
    val subject: String = "",
    val color: String = "#2196F3",
    val notificationMinutesBefore: Int = 15,
    val createdAt: Long = System.currentTimeMillis()
)

data class StudySession(
    val sessionId: String = "",
    val userId: String = "",
    val subject: String = "",
    val startTime: Long = 0,
    val endTime: Long = 0,
    val durationMinutes: Int = 0,
    val note: String = "",
    val date: Long = System.currentTimeMillis()
)

data class DailyProgress(
    val progressId: String = "",
    val userId: String = "",
    val date: Long = System.currentTimeMillis(),
    val studyHoursCompleted: Int = 0,
    val tasksCompleted: Int = 0,
    val sessionsCompleted: Int = 0,
    val streakDays: Int = 0
)

data class AdminMessage(
    val messageId: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val content: String = "",
    val mediaUrls: List<String> = emptyList(),
    val messageType: MessageType = MessageType.TEXT,
    val timestamp: Long = System.currentTimeMillis()
)

enum class MessageType {
    TEXT,
    IMAGE,
    STICKER
}

data class UserActivity(
    val activityId: String = "",
    val userId: String = "",
    val activityType: String = "",
    val description: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
