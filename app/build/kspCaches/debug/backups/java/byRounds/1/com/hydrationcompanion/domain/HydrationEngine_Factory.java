package com.hydrationcompanion.domain;

import com.hydrationcompanion.data.repository.PatternRepository;
import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.data.repository.WaterRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class HydrationEngine_Factory implements Factory<HydrationEngine> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<PatternRepository> patternRepositoryProvider;

  public HydrationEngine_Factory(Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<PatternRepository> patternRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.patternRepositoryProvider = patternRepositoryProvider;
  }

  @Override
  public HydrationEngine get() {
    return newInstance(waterRepositoryProvider.get(), settingsRepositoryProvider.get(), patternRepositoryProvider.get());
  }

  public static HydrationEngine_Factory create(Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<PatternRepository> patternRepositoryProvider) {
    return new HydrationEngine_Factory(waterRepositoryProvider, settingsRepositoryProvider, patternRepositoryProvider);
  }

  public static HydrationEngine newInstance(WaterRepository waterRepository,
      SettingsRepository settingsRepository, PatternRepository patternRepository) {
    return new HydrationEngine(waterRepository, settingsRepository, patternRepository);
  }
}
