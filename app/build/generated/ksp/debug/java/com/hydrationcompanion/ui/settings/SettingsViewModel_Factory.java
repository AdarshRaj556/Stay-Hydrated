package com.hydrationcompanion.ui.settings;

import android.content.Context;
import com.hydrationcompanion.data.repository.PatternRepository;
import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.service.ExportHelper;
import com.hydrationcompanion.service.WorkerScheduler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<PatternRepository> patternRepositoryProvider;

  private final Provider<WorkerScheduler> workerSchedulerProvider;

  private final Provider<ExportHelper> exportHelperProvider;

  public SettingsViewModel_Factory(Provider<Context> contextProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<PatternRepository> patternRepositoryProvider,
      Provider<WorkerScheduler> workerSchedulerProvider,
      Provider<ExportHelper> exportHelperProvider) {
    this.contextProvider = contextProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.patternRepositoryProvider = patternRepositoryProvider;
    this.workerSchedulerProvider = workerSchedulerProvider;
    this.exportHelperProvider = exportHelperProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(contextProvider.get(), settingsRepositoryProvider.get(), patternRepositoryProvider.get(), workerSchedulerProvider.get(), exportHelperProvider.get());
  }

  public static SettingsViewModel_Factory create(Provider<Context> contextProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<PatternRepository> patternRepositoryProvider,
      Provider<WorkerScheduler> workerSchedulerProvider,
      Provider<ExportHelper> exportHelperProvider) {
    return new SettingsViewModel_Factory(contextProvider, settingsRepositoryProvider, patternRepositoryProvider, workerSchedulerProvider, exportHelperProvider);
  }

  public static SettingsViewModel newInstance(Context context,
      SettingsRepository settingsRepository, PatternRepository patternRepository,
      WorkerScheduler workerScheduler, ExportHelper exportHelper) {
    return new SettingsViewModel(context, settingsRepository, patternRepository, workerScheduler, exportHelper);
  }
}
