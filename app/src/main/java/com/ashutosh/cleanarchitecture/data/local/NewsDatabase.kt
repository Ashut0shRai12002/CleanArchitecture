package com.ashutosh.cleanarchitecture.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

import com.ashutosh.cleanarchitecture.data.model.Article

@Database(entities = [Article::class] , version = 2)
@TypeConverters(SourceConverter::class)
abstract class NewsDatabase : RoomDatabase() {
    abstract val newsDao : NewsDao
}