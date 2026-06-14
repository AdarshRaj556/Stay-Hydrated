package com.hydrationcompanion.ui.bottles;

import com.hydrationcompanion.data.repository.BottleRepository;
import com.hydrationcompanion.data.repository.SettingsRepository;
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
public final class BottleManagerViewModel_Factory implements Factory<BottleManagerViewModel> {
  private final Provider<BottleRepository> bottleRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public BottleManagerViewModel_Factory(Provider<BottleRepository> bottleRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.bottleRepositoryProvider = bottleRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public BottleManagerViewModel get() {
    return newInstance(bottleRepositoryProvider.get(), settingsRepositoryProvider.get());
  }

  public static BottleManagerViewModel_Factory create(
      Provider<BottleRepository> bottleRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new BottleManagerViewModel_Factory(bottleRepositoryProvider, settingsRepositoryProvider);
  }

  public static BottleManagerViewModel newInstance(BottleRepository bottleRepository,
      SettingsRepository settingsRepository) {
    return new BottleManagerViewModel(bottleRepository, settingsRepository);
  }
}
