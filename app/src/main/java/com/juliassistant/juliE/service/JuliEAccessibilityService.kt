package com.juliassistant.juliE.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import timber.log.Timber

class JuliEAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Phase 3: route events to ActionExecutor context provider
    }
    
    override fun onInterrupt() {
        Timber.d("AccessibilityService interrupted")
    }
    
    override fun onServiceConnected() {
        super.onServiceConnected()
        Timber.d("AccessibilityService connected")
    }
}
