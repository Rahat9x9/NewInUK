package com.rahatgul.newinuk.di

import android.content.Context
import androidx.room.Room
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.rahatgul.newinuk.data.local.*
import com.rahatgul.newinuk.data.remote.FirebaseDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton
    fun database(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "newinuk.db").build()

    @Provides fun profileDao(db: AppDatabase): ProfileDao = db.profileDao()
    @Provides fun checklistDao(db: AppDatabase): ChecklistDao = db.checklistDao()
    @Provides fun documentDao(db: AppDatabase): DocumentDao = db.documentDao()

    @Provides @Singleton fun firebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()
    @Provides @Singleton fun firestore(): FirebaseFirestore = FirebaseFirestore.getInstance()
    @Provides @Singleton
    fun firebaseDataSource(auth: FirebaseAuth, fs: FirebaseFirestore) = FirebaseDataSource(auth, fs)
}
