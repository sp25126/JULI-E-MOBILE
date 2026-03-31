package com.juliassistant.juliE.core.analytics

import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import javax.inject.Inject
import javax.inject.Singleton

interface AnalyticsTracker {
    fun track(event: AnalyticsEvent)
    fun setUserProperty(key: String, value: String)
}

@Singleton
class FirebaseAnalyticsTracker @Inject constructor(
    private val firebaseAnalytics: FirebaseAnalytics
) : AnalyticsTracker {
    
    override fun track(event: AnalyticsEvent) {
        val bundle = Bundle()
        when (event) {
            is AnalyticsEvent.SttCompleted -> {
                bundle.putLong("duration_ms", event.durationMs)
                bundle.putFloat("confidence", event.confidence)
                bundle.putInt("word_count", event.wordCount)
            }
            is AnalyticsEvent.LlmInferenceCompleted -> {
                bundle.putLong("duration_ms", event.durationMs)
                bundle.putInt("token_count", event.tokenCount)
                bundle.putString("model_name", event.modelName)
            }
            is AnalyticsEvent.ActionExecuted -> {
                bundle.putString("intent_type", event.intentType)
                bundle.putBoolean("success", event.success)
                bundle.putLong("duration_ms", event.durationMs)
            }
            else -> { /* no extra params */ }
        }
        firebaseAnalytics.logEvent(event.name, bundle)
    }
    
    override fun setUserProperty(key: String, value: String) {
        firebaseAnalytics.setUserProperty(key, value)
    }
}
