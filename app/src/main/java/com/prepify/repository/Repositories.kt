package com.prepify.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.prepify.model.AdminMessage
import com.prepify.model.DailyProgress
import com.prepify.model.Note
import com.prepify.model.StudyEvent
import com.prepify.model.StudySession
import com.prepify.model.Task
import com.prepify.model.User
import com.prepify.model.UserActivity
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth
) {
    suspend fun createUser(user: User) {
        firestore.collection("users").document(user.userId).set(user).await()
    }

    suspend fun getUserById(userId: String): User? {
        return firestore.collection("users").document(userId).get().await().toObject(User::class.java)
    }

    suspend fun updateUserStatus(userId: String, isActive: Boolean) {
        firestore.collection("users").document(userId).update(
            mapOf("isActive" to isActive, "lastActive" to System.currentTimeMillis())
        ).await()
    }

    suspend fun updateStudyHourGoal(userId: String, goal: Int) {
        firestore.collection("users").document(userId).update("studyHourGoal", goal).await()
    }

    suspend fun updateTotalStudyHours(userId: String, hours: Int) {
        firestore.collection("users").document(userId).update("totalStudyHours", hours).await()
    }

    suspend fun banUser(userId: String) {
        firestore.collection("users").document(userId).update("isBanned", true).await()
    }

    suspend fun unbanUser(userId: String) {
        firestore.collection("users").document(userId).update("isBanned", false).await()
    }

    suspend fun getAllUsers(): List<User> {
        return firestore.collection("users").get().await().toObjects(User::class.java)
    }

    suspend fun getActiveUsers(): List<User> {
        return firestore.collection("users").whereEqualTo("isActive", true).get().await().toObjects(User::class.java)
    }
}

@Singleton
class NoteRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun addNote(note: Note) {
        firestore.collection("notes").document(note.noteId).set(note).await()
    }

    suspend fun getUserNotes(userId: String): List<Note> {
        return firestore.collection("notes").whereEqualTo("userId", userId)
            .orderBy("updatedAt", Query.Direction.DESCENDING).get().await().toObjects(Note::class.java)
    }

    suspend fun updateNote(note: Note) {
        firestore.collection("notes").document(note.noteId).set(note).await()
    }

    suspend fun deleteNote(noteId: String) {
        firestore.collection("notes").document(noteId).delete().await()
    }

    suspend fun pinNote(noteId: String, isPinned: Boolean) {
        firestore.collection("notes").document(noteId).update("isPinned", isPinned).await()
    }
}

@Singleton
class TaskRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun addTask(task: Task) {
        firestore.collection("tasks").document(task.taskId).set(task).await()
    }

    suspend fun getUserTasks(userId: String): List<Task> {
        return firestore.collection("tasks").whereEqualTo("userId", userId)
            .orderBy("dueDate", Query.Direction.ASCENDING).get().await().toObjects(Task::class.java)
    }

    suspend fun updateTask(task: Task) {
        firestore.collection("tasks").document(task.taskId).set(task).await()
    }

    suspend fun deleteTask(taskId: String) {
        firestore.collection("tasks").document(taskId).delete().await()
    }

    suspend fun completeTask(taskId: String) {
        firestore.collection("tasks").document(taskId).update("isCompleted", true).await()
    }
}

@Singleton
class EventRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun addEvent(event: StudyEvent) {
        firestore.collection("events").document(event.eventId).set(event).await()
    }

    suspend fun getUserEvents(userId: String): List<StudyEvent> {
        return firestore.collection("events").whereEqualTo("userId", userId)
            .orderBy("startTime", Query.Direction.ASCENDING).get().await().toObjects(StudyEvent::class.java)
    }

    suspend fun updateEvent(event: StudyEvent) {
        firestore.collection("events").document(event.eventId).set(event).await()
    }

    suspend fun deleteEvent(eventId: String) {
        firestore.collection("events").document(eventId).delete().await()
    }

    suspend fun getUpcomingEvents(userId: String, currentTime: Long): List<StudyEvent> {
        return firestore.collection("events").whereEqualTo("userId", userId)
            .whereGreaterThanOrEqualTo("startTime", currentTime)
            .orderBy("startTime", Query.Direction.ASCENDING).get().await().toObjects(StudyEvent::class.java)
    }
}

@Singleton
class StudySessionRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun addSession(session: StudySession) {
        firestore.collection("study_sessions").document(session.sessionId).set(session).await()
    }

    suspend fun getUserSessions(userId: String): List<StudySession> {
        return firestore.collection("study_sessions").whereEqualTo("userId", userId)
            .orderBy("date", Query.Direction.DESCENDING).get().await().toObjects(StudySession::class.java)
    }

    suspend fun getTodaysSessions(userId: String, startOfDay: Long, endOfDay: Long): List<StudySession> {
        return firestore.collection("study_sessions").whereEqualTo("userId", userId)
            .whereGreaterThanOrEqualTo("date", startOfDay)
            .whereLessThanOrEqualTo("date", endOfDay).get().await().toObjects(StudySession::class.java)
    }
}

@Singleton
class ProgressRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun addDailyProgress(progress: DailyProgress) {
        firestore.collection("daily_progress").document(progress.progressId).set(progress).await()
    }

    suspend fun getDailyProgress(userId: String, date: Long): DailyProgress? {
        return firestore.collection("daily_progress").whereEqualTo("userId", userId)
            .whereEqualTo("date", date).get().await().documents.firstOrNull()?.toObject(DailyProgress::class.java)
    }

    suspend fun getUserProgress(userId: String): List<DailyProgress> {
        return firestore.collection("daily_progress").whereEqualTo("userId", userId)
            .orderBy("date", Query.Direction.DESCENDING).get().await().toObjects(DailyProgress::class.java)
    }

    suspend fun updateDailyProgress(progress: DailyProgress) {
        firestore.collection("daily_progress").document(progress.progressId).set(progress).await()
    }
}

@Singleton
class AdminRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun sendAdminMessage(message: AdminMessage) {
        firestore.collection("admin_messages").document(message.messageId).set(message).await()
    }

    suspend fun getAdminMessages(): List<AdminMessage> {
        return firestore.collection("admin_messages").orderBy("timestamp", Query.Direction.DESCENDING)
            .get().await().toObjects(AdminMessage::class.java)
    }

    suspend fun logUserActivity(activity: UserActivity) {
        firestore.collection("user_activities").document(activity.activityId).set(activity).await()
    }

    suspend fun getUserActivities(userId: String): List<UserActivity> {
        return firestore.collection("user_activities").whereEqualTo("userId", userId)
            .orderBy("timestamp", Query.Direction.DESCENDING).get().await().toObjects(UserActivity::class.java)
    }

    suspend fun getUserStudyData(userId: String): Map<String, Any?> {
        return mapOf(
            "notes" to firestore.collection("notes").whereEqualTo("userId", userId).get().await().size(),
            "tasks" to firestore.collection("tasks").whereEqualTo("userId", userId).get().await().size(),
            "events" to firestore.collection("events").whereEqualTo("userId", userId).get().await().size(),
            "sessions" to firestore.collection("study_sessions").whereEqualTo("userId", userId).get().await().size()
        )
    }
}
