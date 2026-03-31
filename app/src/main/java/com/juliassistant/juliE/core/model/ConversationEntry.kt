package com.juliassistant.juliE.core.model

import com.juliassistant.juliE.core.database.entity.ConversationEntryEntity

data class ConversationEntry(
    val id: String,
    val userText: String,
    val assistantText: String,
    val intentType: String,
    val wasActionExecuted: Boolean,
    val timestamp: Long,
    val durationMs: Long
)

// Mapper extensions
fun ConversationEntryEntity.toDomain() = ConversationEntry(
    id = id,
    userText = userText,
    assistantText = assistantText,
    intentType = intentType,
    wasActionExecuted = wasActionExecuted,
    timestamp = timestamp,
    durationMs = durationMs
)

fun ConversationEntry.toEntity() = ConversationEntryEntity(
    id = id,
    userText = userText,
    assistantText = assistantText,
    intentType = intentType,
    wasActionExecuted = wasActionExecuted,
    timestamp = timestamp,
    durationMs = durationMs
)
