package com.hydrationcompanion.service;

import android.content.Context;
import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.data.repository.WaterRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class ExportHelper_Factory implements Factory<ExportHelper> {
  private final Provider<Context> contextProvider;

  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public ExportHelper_Factory(Provider<Context> contextProvider,
      Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.contextProvider = contextProvider;
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public ExportHelper get() {
    return newInstance(contextProvider.get(), waterRepositoryProvider.get(), settingsRepositoryProvider.get());
  }

  public static ExportHelper_Factory create(Provider<Context> contextProvider,
      Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new ExportHelper_Factory(contextProvider, waterRepositoryProvider, settingsRepositoryProvider);
  }

  public static ExportHelper newInstance(Context context, WaterRepository waterRepository,
      SettingsRepository settingsRepository) {
    return new ExportHelper(context, waterRepository, settingsRepository);
  }
}
