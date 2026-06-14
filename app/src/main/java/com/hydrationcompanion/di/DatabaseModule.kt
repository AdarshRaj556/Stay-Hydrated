package com.hydrationcompanion.di

import android.content.Context
import androidx.room.Room
import com.hydrationcompanion.data.dao.AppSettingsDao
import com.hydrationcompanion.data.dao.BottleDao
import com.hydrationcompanion.data.dao.HydrationPatternDao
import com.hydrationcompanion.data.dao.ReminderHistoryDao
import com.hydrationcompanion.data.dao.WaterEntryDao
import com.hydrationcompanion.data.db.HydrationDatabase
import com.hydrationcompanion.provider.ActivityProvider
import com.hydrationcompanion.provider.AiRecommendationProvider
import com.hydrationcompanion.provider.CloudSyncProvider
import com.hydrationcompanion.provider.WeatherProvider
import com.hydrationcompanion.provider.stub.StubActivityProvider
import com.hydrationcompanion.provider.stub.StubAiProvider
import com.hydrationcompanion.provider.stub.StubCloudSyncProvider
import com.hydrationcompanion.provider.stub.StubWeatherProvider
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
    fun provideDatabase(@ApplicationContext context: Context): HydrationDatabase =
        Room.databaseBuilder(context, HydrationDatabase::class.java, "hydration.db")
            .addMigrations(HydrationDatabase.MIGRATION_1_2)
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideWaterEntryDao(db: HydrationDatabase): WaterEntryDao = db.waterEntryDao()
    @Provides fun provideAppSettingsDao(db: HydrationDatabase): AppSettingsDao = db.appSettingsDao()
    @Provides fun provideReminderHistoryDao(db: HydrationDatabase): ReminderHistoryDao = db.reminderHistoryDao()
    @Provides fun provideBottleDao(db: HydrationDatabase): BottleDao = db.bottleDao()
    @Provides fun provideHydrationPatternDao(db: HydrationDatabase): HydrationPatternDao = db.hydrationPatternDao()
}

@Module
@InstallIn(SingletonComponent::class)
object ProviderModule {

    @Provides @Singleton
    fun provideWeatherProvider(stub: StubWeatherProvider): WeatherProvider = stub

    @Provides @Singleton
    fun provideActivityProvider(stub: StubActivityProvider): ActivityProvider = stub

    @Provides @Singleton
    fun provideCloudSyncProvider(stub: StubCloudSyncProvider): CloudSyncProvider = stub

    @Provides @Singleton
    fun provideAiProvider(stub: StubAiProvider): AiRecommendationProvider = stub
}
