package com.example.aptiace.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.aptiace.data.local.dao.TopicDao
import com.example.aptiace.data.local.entity.AchievementEntity
import com.example.aptiace.data.local.entity.BookmarkEntity
import com.example.aptiace.data.local.entity.CategoryEntity
import com.example.aptiace.data.local.entity.LessonEntity
import com.example.aptiace.data.local.entity.MockTestEntity
import com.example.aptiace.data.local.entity.QuestionEntity
import com.example.aptiace.data.local.entity.TopicEntity

@Database(
    entities = [
        CategoryEntity::class,
        TopicEntity::class,
        LessonEntity::class,
        QuestionEntity::class,
        MockTestEntity::class,
        BookmarkEntity::class,
        AchievementEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun topicDao(): TopicDao
    abstract fun categoryDao(): com.example.aptiace.data.local.dao.CategoryDao
    abstract fun lessonDao(): com.example.aptiace.data.local.dao.LessonDao
    abstract fun questionDao(): com.example.aptiace.data.local.dao.QuestionDao
}
