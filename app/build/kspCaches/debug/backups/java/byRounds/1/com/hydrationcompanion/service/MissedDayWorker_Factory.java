package com.hydrationcompanion.service;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.data.repository.WaterRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class MissedDayWorker_Factory {
  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<NotificationHelper> notificationHelperProvider;

  public MissedDayWorker_Factory(Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.notificationHelperProvider = notificationHelperProvider;
  }

  public MissedDayWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, waterRepositoryProvider.get(), settingsRepositoryProvider.get(), notificationHelperProvider.get());
  }

  public static MissedDayWorker_Factory create(Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider) {
    return new MissedDayWorker_Factory(waterRepositoryProvider, settingsRepositoryProvider, notificationHelperProvider);
  }

  public static MissedDayWorker newInstance(Context context, WorkerParameters params,
      WaterRepository waterRepository, SettingsRepository settingsRepository,
      NotificationHelper notificationHelper) {
    return new MissedDayWorker(context, params, waterRepository, settingsRepository, notificationHelper);
  }
}
