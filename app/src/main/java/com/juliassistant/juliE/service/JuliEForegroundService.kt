package com.juliassistant.juliE.service

import android.app.Notification
import android.app.Service
import android.content.Intent
import android.os.IBinder

class JuliEForegroundService : Service() {
    companion object {
        const val ACTION_START = "com.juliassistant.juliE.START_SERVICE"
        const val ACTION_STOP = "com.juliassistant.juliE.STOP_SERVICE"
        const val NOTIFICATION_ID = 1001
        const val CHANNEL_ID = "juliE_service_channel"
    }
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> startListeningService()
            ACTION_STOP -> stopSelf()
        }
        return START_STICKY
    }
    
    private fun startListeningService() {
        createNotificationChannel()
        val notification = buildForegroundNotification()
        startForeground(NOTIFICATION_ID, notification)
        // Phase 3: initialize wake-word + audio capture here
    }
    
    private fun createNotificationChannel() { /* create IMPORTANCE_LOW channel */ }
    
    @Suppress("DEPRECATION")
    private fun buildForegroundNotification(): Notification { 
        return Notification.Builder(this, CHANNEL_ID)
            .setContentTitle("JULI-E is active")
            .setContentText("Listening for wake word...")
            .build()
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
}
