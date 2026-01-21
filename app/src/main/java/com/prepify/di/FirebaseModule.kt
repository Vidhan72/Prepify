package com.prepify.di

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.prepify.repository.AdminRepository
import com.prepify.repository.EventRepository
import com.prepify.repository.NoteRepository
import com.prepify.repository.ProgressRepository
import com.prepify.repository.StudySessionRepository
import com.prepify.repository.TaskRepository
import com.prepify.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideFirebaseFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun provideUserRepository(
        firestore: FirebaseFirestore,
        auth: FirebaseAuth
    ): UserRepository = UserRepository(firestore, auth)

    @Provides
    @Singleton
    fun provideNoteRepository(firestore: FirebaseFirestore): NoteRepository = NoteRepository(firestore)

    @Provides
    @Singleton
    fun provideTaskRepository(firestore: FirebaseFirestore): TaskRepository = TaskRepository(firestore)

    @Provides
    @Singleton
    fun provideEventRepository(firestore: FirebaseFirestore): EventRepository = EventRepository(firestore)

    @Provides
    @Singleton
    fun provideStudySessionRepository(firestore: FirebaseFirestore): StudySessionRepository = StudySessionRepository(firestore)

    @Provides
    @Singleton
    fun provideProgressRepository(firestore: FirebaseFirestore): ProgressRepository = ProgressRepository(firestore)

    @Provides
    @Singleton
    fun provideAdminRepository(firestore: FirebaseFirestore): AdminRepository = AdminRepository(firestore)
}
