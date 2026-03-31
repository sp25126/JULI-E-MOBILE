package com.juliassistant.juliE.core.model

import com.juliassistant.juliE.core.analytics.AnalyticsEvent
import com.juliassistant.juliE.core.database.entity.ConversationEntryEntity
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.util.UUID

class JuliIntentTest {

    @Test
    fun `test JuliIntent initialization and data access`() {
        val intent = JuliIntent.OpenApp(packageName = "com.spotify.music", appName = "Spotify")
        assertEquals("com.spotify.music", intent.packageName)
        assertEquals("Spotify", intent.appName)
    }

    @Test
    fun `test ConversationEntry mapping toEntity and toDomain`() {
        val domainEntry = ConversationEntry(
            id = UUID.randomUUID().toString(),
            userText = "Turn on the lights",
            assistantText = "Turning on the lights",
            intentType = "SmartHomeControl",
            wasActionExecuted = true,
            timestamp = 1620000000L,
            durationMs = 450L
        )

        val entity = domainEntry.toEntity()
        assertEquals(domainEntry.id, entity.id)
        assertEquals(domainEntry.userText, entity.userText)
        assertEquals(domainEntry.assistantText, entity.assistantText)
        assertTrue(entity.wasActionExecuted)

        val mappedBack = entity.toDomain()
        assertEquals(domainEntry, mappedBack)
    }

    @Test
    fun `test AssistantState transitions`() {
        val states = listOf(
            AssistantState.Idle,
            AssistantState.Listening,
            AssistantState.Processing,
            AssistantState.Speaking("Hello"),
            AssistantState.Executing(JuliIntent.ToggleWifi(true)),
            AssistantState.Error("Failed to connect", retryable = true)
        )

        assertTrue(states[0] is AssistantState.Idle)
        assertTrue(states[3] is AssistantState.Speaking)
        assertEquals("Hello", (states[3] as AssistantState.Speaking).text)
    }

    @Test
    fun `test AnalyticsEvent names are non-empty`() {
        val events = listOf(
            AnalyticsEvent.AppOpened,
            AnalyticsEvent.ServiceStarted,
            AnalyticsEvent.WakeWordDetected,
            AnalyticsEvent.SttCompleted(100L, 0.9f, 5),
            AnalyticsEvent.LlmInferenceCompleted(500L, 10, "tinyllama"),
            AnalyticsEvent.IntentClassified("OpenApp", 0.95f),
            AnalyticsEvent.ActionExecuted("OpenApp", true, 50L),
            AnalyticsEvent.SmartHomeCommandSent("google_home", "LIGHT", true),
            AnalyticsEvent.ErrorOccurred("NetworkError", "api_call"),
            AnalyticsEvent.OnboardingStepCompleted(1),
            AnalyticsEvent.OnboardingCompleted
        )

        events.forEach { event ->
            assertTrue(event.name.isNotEmpty())
        }
    }
}
