package com.ashutosh.cleanarchitecture.data.local

import androidx.room.TypeConverter
import com.ashutosh.cleanarchitecture.data.model.Source
import com.google.gson.Gson

class SourceConverter {

    @TypeConverter
    fun fromSource(source: Source): String {
        return Gson().toJson(source)
    }

    @TypeConverter
    fun toSource(sourceString: String): Source {
        return Gson().fromJson(sourceString, Source::class.java)
    }
}
