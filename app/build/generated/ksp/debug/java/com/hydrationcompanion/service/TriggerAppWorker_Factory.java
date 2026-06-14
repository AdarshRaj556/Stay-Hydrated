package com.hydrationcompanion.service;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.data.repository.WaterRepository;
import com.hydrationcompanion.domain.HydrationEngine;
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
public final class TriggerAppWorker_Factory {
  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<NotificationHelper> notificationHelperProvider;

  private final Provider<HydrationEngine> hydrationEngineProvider;

  public TriggerAppWorker_Factory(Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<HydrationEngine> hydrationEngineProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.notificationHelperProvider = notificationHelperProvider;
    this.hydrationEngineProvider = hydrationEngineProvider;
  }

  public TriggerAppWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, waterRepositoryProvider.get(), settingsRepositoryProvider.get(), notificationHelperProvider.get(), hydrationEngineProvider.get());
  }

  public static TriggerAppWorker_Factory create(Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<HydrationEngine> hydrationEngineProvider) {
    return new TriggerAppWorker_Factory(waterRepositoryProvider, settingsRepositoryProvider, notificationHelperProvider, hydrationEngineProvider);
  }

  public static TriggerAppWorker newInstance(Context context, WorkerParameters params,
      WaterRepository waterRepository, SettingsRepository settingsRepository,
      NotificationHelper notificationHelper, HydrationEngine hydrationEngine) {
    return new TriggerAppWorker(context, params, waterRepository, settingsRepository, notificationHelper, hydrationEngine);
  }
}
