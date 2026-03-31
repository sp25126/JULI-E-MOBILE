package com.juliassistant.juliE.core.model

sealed class JuliIntent {
    data class OpenApp(val packageName: String, val appName: String) : JuliIntent()
    data class CallContact(val contactName: String, val phoneNumber: String?) : JuliIntent()
    data class SendMessage(val contactName: String, val message: String, val app: MessagingApp) : JuliIntent()
    data class SetVolume(val streamType: AudioStream, val levelPercent: Int) : JuliIntent()
    data class ToggleWifi(val enable: Boolean) : JuliIntent()
    data class ToggleBluetooth(val enable: Boolean) : JuliIntent()
    data class SmartHomeControl(val deviceId: String, val command: String, val params: Map<String, Any>) : JuliIntent()
    data class QueryKnowledge(val query: String, val ragContext: List<String>) : JuliIntent()
    data class SetReminder(val title: String, val triggerAtMillis: Long) : JuliIntent()
    data class SetAlarm(val hour: Int, val minute: Int, val label: String?) : JuliIntent()
    data class SystemSetting(val setting: SystemSettingType, val value: Any) : JuliIntent()
    object Unknown : JuliIntent()
}

enum class MessagingApp { WHATSAPP, SMS, TELEGRAM }
enum class AudioStream { MUSIC, RING, ALARM, NOTIFICATION }
enum class SystemSettingType { BRIGHTNESS, NIGHT_LIGHT, AIRPLANE_MODE, SCREEN_TIMEOUT }
