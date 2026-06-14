package com.hydrationcompanion.ui.home;

import com.hydrationcompanion.data.repository.BottleRepository;
import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.data.repository.WaterRepository;
import com.hydrationcompanion.domain.HydrationEngine;
import com.hydrationcompanion.service.PendingLogEvent;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<BottleRepository> bottleRepositoryProvider;

  private final Provider<HydrationEngine> hydrationEngineProvider;

  private final Provider<PendingLogEvent> pendingLogEventProvider;

  public HomeViewModel_Factory(Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<BottleRepository> bottleRepositoryProvider,
      Provider<HydrationEngine> hydrationEngineProvider,
      Provider<PendingLogEvent> pendingLogEventProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.bottleRepositoryProvider = bottleRepositoryProvider;
    this.hydrationEngineProvider = hydrationEngineProvider;
    this.pendingLogEventProvider = pendingLogEventProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(waterRepositoryProvider.get(), settingsRepositoryProvider.get(), bottleRepositoryProvider.get(), hydrationEngineProvider.get(), pendingLogEventProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<BottleRepository> bottleRepositoryProvider,
      Provider<HydrationEngine> hydrationEngineProvider,
      Provider<PendingLogEvent> pendingLogEventProvider) {
    return new HomeViewModel_Factory(waterRepositoryProvider, settingsRepositoryProvider, bottleRepositoryProvider, hydrationEngineProvider, pendingLogEventProvider);
  }

  public static HomeViewModel newInstance(WaterRepository waterRepository,
      SettingsRepository settingsRepository, BottleRepository bottleRepository,
      HydrationEngine hydrationEngine, PendingLogEvent pendingLogEvent) {
    return new HomeViewModel(waterRepository, settingsRepository, bottleRepository, hydrationEngine, pendingLogEvent);
  }
}
