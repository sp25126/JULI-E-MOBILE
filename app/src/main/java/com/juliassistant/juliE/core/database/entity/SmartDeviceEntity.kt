package com.juliassistant.juliE.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "smart_devices")
data class SmartDeviceEntity(
    @PrimaryKey val id: String,
    val name: String,
    val type: String,                       // LIGHT, THERMOSTAT, SWITCH, etc.
    val provider: String,                   // GOOGLE_HOME, HOME_ASSISTANT, LAN, BLE
    val lastKnownState: String,             // JSON string of state
    val isReachable: Boolean,
    val lastUpdated: Long
)
