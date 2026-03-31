package com.juliassistant.juliE.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "conversation_entries")
data class ConversationEntryEntity(
    @PrimaryKey val id: String, // UUID
    val userText: String,
    val assistantText: String,
    val intentType: String,
    val wasActionExecuted: Boolean,
    val timestamp: Long, // epochMillis
    val durationMs: Long // end-to-end latency
)
