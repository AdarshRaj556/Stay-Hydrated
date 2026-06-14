package com.hydrationcompanion;

import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.service.WorkerScheduler;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<WorkerScheduler> workerSchedulerProvider;

  public MainActivity_MembersInjector(Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<WorkerScheduler> workerSchedulerProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.workerSchedulerProvider = workerSchedulerProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<WorkerScheduler> workerSchedulerProvider) {
    return new MainActivity_MembersInjector(settingsRepositoryProvider, workerSchedulerProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectSettingsRepository(instance, settingsRepositoryProvider.get());
    injectWorkerScheduler(instance, workerSchedulerProvider.get());
  }

  @InjectedFieldSignature("com.hydrationcompanion.MainActivity.settingsRepository")
  public static void injectSettingsRepository(MainActivity instance,
      SettingsRepository settingsRepository) {
    instance.settingsRepository = settingsRepository;
  }

  @InjectedFieldSignature("com.hydrationcompanion.MainActivity.workerScheduler")
  public static void injectWorkerScheduler(MainActivity instance, WorkerScheduler workerScheduler) {
    instance.workerScheduler = workerScheduler;
  }
}
