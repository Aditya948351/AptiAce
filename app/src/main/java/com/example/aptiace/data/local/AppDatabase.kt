package com.example.aptiace.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.aptiace.data.local.dao.TopicDao
import com.example.aptiace.data.local.entity.TopicEntity

@Database(
    entities = [TopicEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract val topicDao: TopicDao
}
