package com.juliassistant.juliE.core.analytics

// Define ALL analytics events as a sealed class:
sealed class AnalyticsEvent(val name: String) {
    
    // Session events
    object AppOpened : AnalyticsEvent("app_opened")
    object ServiceStarted : AnalyticsEvent("service_started")
    object ServiceStopped : AnalyticsEvent("service_stopped")
    
    // Voice pipeline events
    object WakeWordDetected : AnalyticsEvent("wake_word_detected")
    data class SttCompleted(
        val durationMs: Long, val confidence: Float, val wordCount: Int
    ) : AnalyticsEvent("stt_completed")
    data class LlmInferenceCompleted(
        val durationMs: Long, val tokenCount: Int, val modelName: String
    ) : AnalyticsEvent("llm_inference_completed")
    
    // Intent events
    data class IntentClassified(
        val intentType: String, val confidence: Float
    ) : AnalyticsEvent("intent_classified")
    data class ActionExecuted(
        val intentType: String, val success: Boolean, val durationMs: Long
    ) : AnalyticsEvent("action_executed")
    
    // Smart home events
    data class SmartHomeCommandSent(
        val provider: String, val deviceType: String, val success: Boolean
    ) : AnalyticsEvent("smart_home_command")
    
    // Error events
    data class ErrorOccurred(
        val errorType: String, val context: String
    ) : AnalyticsEvent("error_occurred")
    
    // Onboarding events
    data class OnboardingStepCompleted(val step: Int) : AnalyticsEvent("onboarding_step")
    object OnboardingCompleted : AnalyticsEvent("onboarding_completed")
}
