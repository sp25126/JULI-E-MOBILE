package com.juliassistant.juliE.core.ui

import androidx.compose.ui.unit.dp
import com.juliassistant.juliE.core.ui.designsystem.JuliESpacing
import com.juliassistant.juliE.core.ui.designsystem.MinTouchTarget
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class SpacingTest {

    @Test
    fun `verify all JuliESpacing values are multiples of 4dp grid`() {
        assertEquals(0f, JuliESpacing.xxs.value % 4f)
        assertEquals(0f, JuliESpacing.xs.value % 4f)
        assertEquals(0f, JuliESpacing.sm.value % 4f)
        assertEquals(0f, JuliESpacing.md.value % 4f)
        assertEquals(0f, JuliESpacing.lg.value % 4f)
        assertEquals(0f, JuliESpacing.xl.value % 4f)
        assertEquals(0f, JuliESpacing.xxl.value % 4f)
        assertEquals(0f, JuliESpacing.xxxl.value % 4f)
        assertEquals(0f, JuliESpacing.huge.value % 4f)
        assertEquals(0f, JuliESpacing.giant.value % 4f)
        
        // xxxs is an exception, it's 2dp (micro spacing)
        assertEquals(2f, JuliESpacing.xxxs.value)
    }

    @Test
    fun `verify minimum touch target complies with WCAG 2_1 AA`() {
        // WCAG requires at least 44x44 CSS pixels. Android MD recommends 48dp minimum.
        assertTrue(MinTouchTarget >= 48.dp, "Touch target must be >= 48.dp for WCAG AA compliance")
    }
}
