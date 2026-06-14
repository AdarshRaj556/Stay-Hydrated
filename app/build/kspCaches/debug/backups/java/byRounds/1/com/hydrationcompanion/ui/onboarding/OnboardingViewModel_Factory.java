package com.hydrationcompanion.ui.onboarding;

import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.service.WorkerScheduler;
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
public final class OnboardingViewModel_Factory implements Factory<OnboardingViewModel> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<WorkerScheduler> workerSchedulerProvider;

  public OnboardingViewModel_Factory(Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<WorkerScheduler> workerSchedulerProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.workerSchedulerProvider = workerSchedulerProvider;
  }

  @Override
  public OnboardingViewModel get() {
    return newInstance(settingsRepositoryProvider.get(), workerSchedulerProvider.get());
  }

  public static OnboardingViewModel_Factory create(
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<WorkerScheduler> workerSchedulerProvider) {
    return new OnboardingViewModel_Factory(settingsRepositoryProvider, workerSchedulerProvider);
  }

  public static OnboardingViewModel newInstance(SettingsRepository settingsRepository,
      WorkerScheduler workerScheduler) {
    return new OnboardingViewModel(settingsRepository, workerScheduler);
  }
}
