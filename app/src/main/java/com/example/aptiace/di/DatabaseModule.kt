package com.example.aptiace.di

import android.app.Application
import androidx.room.Room
import com.example.aptiace.data.local.AppDatabase
import com.example.aptiace.data.local.dao.CategoryDao
import com.example.aptiace.data.local.dao.LessonDao
import com.example.aptiace.data.local.dao.QuestionDao
import com.example.aptiace.data.local.dao.TopicDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            "aptiace_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideTopicDao(db: AppDatabase): TopicDao {
        return db.topicDao()
    }

    @Provides
    @Singleton
    fun provideCategoryDao(db: AppDatabase): CategoryDao {
        return db.categoryDao()
    }

    @Provides
    @Singleton
    fun provideLessonDao(db: AppDatabase): LessonDao {
        return db.lessonDao()
    }

    @Provides
    @Singleton
    fun provideQuestionDao(db: AppDatabase): QuestionDao {
        return db.questionDao()
    }
}
