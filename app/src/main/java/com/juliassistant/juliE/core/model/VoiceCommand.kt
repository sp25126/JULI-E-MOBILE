package com.juliassistant.juliE.core.model

import java.util.UUID

data class VoiceCommand(
    val id: String = UUID.randomUUID().toString(),
    val transcript: String,
    val confidence: Float,          // 0.0 - 1.0
    val timestamp: Long = System.currentTimeMillis(),
    val source: InputSource = InputSource.VOICE
)

enum class InputSource { VOICE, TEXT, DEEP_LINK }
