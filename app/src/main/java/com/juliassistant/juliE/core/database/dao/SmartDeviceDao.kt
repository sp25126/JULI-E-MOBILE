package com.juliassistant.juliE.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.juliassistant.juliE.core.database.entity.SmartDeviceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SmartDeviceDao {
    @Query("SELECT * FROM smart_devices")
    fun getAllDevices(): Flow<List<SmartDeviceEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(device: SmartDeviceEntity)
    
    @Query("DELETE FROM smart_devices WHERE id = :deviceId")
    suspend fun delete(deviceId: String)
    
    @Query("UPDATE smart_devices SET lastKnownState = :state, lastUpdated = :timestamp WHERE id = :deviceId")
    suspend fun updateState(deviceId: String, state: String, timestamp: Long)
}
