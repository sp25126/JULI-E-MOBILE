package com.juliassistant.juliE.core.model

sealed class AssistantState {
    object Idle : AssistantState() // not listening
    object Listening : AssistantState() // hotword detected, recording
    object Processing : AssistantState() // STT + LLM running
    data class Speaking(val text: String) : AssistantState() // TTS playing
    data class Executing(val intent: JuliIntent) : AssistantState()
    data class Error(val message: String, val retryable: Boolean) : AssistantState()
}
