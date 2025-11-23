package com.ashutosh.cleanarchitecture.data.local

import android.content.Context
import androidx.room.Room

object RoomInstance {

    @Volatile
    private var INSTANCE: NewsDatabase? = null

    fun getDatabase(context: Context): NewsDatabase =
        INSTANCE ?: synchronized(this) {
            INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
        }

    private fun buildDatabase(context: Context): NewsDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            NewsDatabase::class.java,
            "news_db"
        ).build()
    }
}
