package com.juliassistant.juliE.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.juliassistant.juliE.core.database.entity.ConversationEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ConversationDao {
    @Query("SELECT * FROM conversation_entries ORDER BY timestamp DESC LIMIT :limit")
    fun getRecentEntries(limit: Int = 50): Flow<List<ConversationEntryEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: ConversationEntryEntity)
    
    @Query("DELETE FROM conversation_entries")
    suspend fun clearAll()
    
    @Query("SELECT COUNT(*) FROM conversation_entries")
    suspend fun getCount(): Int
}
