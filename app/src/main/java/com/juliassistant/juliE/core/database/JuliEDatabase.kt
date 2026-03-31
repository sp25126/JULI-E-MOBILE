package com.juliassistant.juliE.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.juliassistant.juliE.core.database.dao.ConversationDao
import com.juliassistant.juliE.core.database.dao.SmartDeviceDao
import com.juliassistant.juliE.core.database.entity.ConversationEntryEntity
import com.juliassistant.juliE.core.database.entity.SmartDeviceEntity

@Database(
    entities = [ConversationEntryEntity::class, SmartDeviceEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class JuliEDatabase : RoomDatabase() {
    abstract fun conversationDao(): ConversationDao
    abstract fun smartDeviceDao(): SmartDeviceDao
}
