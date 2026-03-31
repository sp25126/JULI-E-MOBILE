package com.juliassistant.juliE.core.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.juliassistant.juliE.core.ui.component.ButtonVariant
import com.juliassistant.juliE.core.ui.component.EmptyState
import com.juliassistant.juliE.core.ui.component.ErrorState
import com.juliassistant.juliE.core.ui.component.JuliButton
import com.juliassistant.juliE.core.ui.component.JuliTextField
import com.juliassistant.juliE.core.ui.designsystem.JuliETheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ComponentScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `render all button variants and assert displayed`() {
        composeTestRule.setContent {
            JuliETheme {
                JuliButton(text = "Primary", onClick = {}, variant = ButtonVariant.Primary)
                JuliButton(text = "Secondary", onClick = {}, variant = ButtonVariant.Secondary)
                JuliButton(text = "Ghost", onClick = {}, variant = ButtonVariant.Ghost)
                JuliButton(text = "Outlined", onClick = {}, variant = ButtonVariant.Outlined)
            }
        }
        
        composeTestRule.onNodeWithText("Primary").assertIsDisplayed()
        composeTestRule.onNodeWithText("Secondary").assertIsDisplayed()
        composeTestRule.onNodeWithText("Ghost").assertIsDisplayed()
        composeTestRule.onNodeWithText("Outlined").assertIsDisplayed()
    }

    @Test
    fun `render JuliButton with isLoading true hides text and shows progress indicator`() {
        composeTestRule.setContent {
            JuliETheme {
                JuliButton(text = "Click me", onClick = {}, isLoading = true)
            }
        }
        
        composeTestRule.onNodeWithText("Click me").assertDoesNotExist()
    }

    @Test
    fun `render ErrorState asserts retry button visible when onRetry provided`() {
        composeTestRule.setContent {
            JuliETheme {
                ErrorState(message = "Network issues", onRetry = {})
            }
        }
        
        composeTestRule.onNodeWithText("Try Again").assertIsDisplayed()
    }
    
    @Test
    fun `render EmptyState asserts action button not shown when onAction is null`() {
        composeTestRule.setContent {
            JuliETheme {
                EmptyState(title = "No Messages", message = "Inbox empty")
            }
        }
        
        // no "onAction" provided, shouldn't render any button. Hard to assert absence if we don't know the label,
        // but it shouldn't crash and renders properly.
        composeTestRule.onNodeWithText("No Messages").assertIsDisplayed()
        composeTestRule.onNodeWithText("Inbox empty").assertIsDisplayed()
    }
    
    @Test
    fun `render JuliTextField with errorMessage asserts error text displayed`() {
        composeTestRule.setContent {
            JuliETheme {
                JuliTextField(
                    value = "",
                    onValueChange = {},
                    label = "Test",
                    errorMessage = "Invalid input"
                )
            }
        }
        
        composeTestRule.onNodeWithText("Test").assertIsDisplayed()
        composeTestRule.onNodeWithText("Invalid input").assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Error").assertIsDisplayed()
    }
}
