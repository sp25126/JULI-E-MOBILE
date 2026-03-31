package com.juliassistant.juliE.core.di

import android.content.Context
import androidx.room.Room
import com.juliassistant.juliE.core.database.JuliEDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideJuliEDatabase(@ApplicationContext context: Context): JuliEDatabase =
        Room.databaseBuilder(context, JuliEDatabase::class.java, "juliE_db")
            .fallbackToDestructiveMigration() // replace with proper migrations later
            .build()
}
