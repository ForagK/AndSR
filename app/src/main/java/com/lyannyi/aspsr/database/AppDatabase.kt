package com.lyannyi.aspsr.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.lyannyi.aspsr.dao.NoteDao
import com.lyannyi.aspsr.entity.Note
import com.lyannyi.aspsr.data.Converters

@Database(entities = [Note::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}
