package com.hydrationcompanion.service;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.data.repository.WaterRepository;
import com.hydrationcompanion.domain.HydrationEngine;
import com.hydrationcompanion.domain.PatternAnalyzer;
import com.hydrationcompanion.domain.ReminderScorer;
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
public final class HydrationCheckWorker_Factory {
  private final Provider<HydrationEngine> hydrationEngineProvider;

  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<NotificationHelper> notificationHelperProvider;

  private final Provider<ReminderScorer> reminderScorerProvider;

  private final Provider<PatternAnalyzer> patternAnalyzerProvider;

  public HydrationCheckWorker_Factory(Provider<HydrationEngine> hydrationEngineProvider,
      Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<ReminderScorer> reminderScorerProvider,
      Provider<PatternAnalyzer> patternAnalyzerProvider) {
    this.hydrationEngineProvider = hydrationEngineProvider;
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.notificationHelperProvider = notificationHelperProvider;
    this.reminderScorerProvider = reminderScorerProvider;
    this.patternAnalyzerProvider = patternAnalyzerProvider;
  }

  public HydrationCheckWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, hydrationEngineProvider.get(), waterRepositoryProvider.get(), settingsRepositoryProvider.get(), notificationHelperProvider.get(), reminderScorerProvider.get(), patternAnalyzerProvider.get());
  }

  public static HydrationCheckWorker_Factory create(
      Provider<HydrationEngine> hydrationEngineProvider,
      Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<ReminderScorer> reminderScorerProvider,
      Provider<PatternAnalyzer> patternAnalyzerProvider) {
    return new HydrationCheckWorker_Factory(hydrationEngineProvider, waterRepositoryProvider, settingsRepositoryProvider, notificationHelperProvider, reminderScorerProvider, patternAnalyzerProvider);
  }

  public static HydrationCheckWorker newInstance(Context context, WorkerParameters params,
      HydrationEngine hydrationEngine, WaterRepository waterRepository,
      SettingsRepository settingsRepository, NotificationHelper notificationHelper,
      ReminderScorer reminderScorer, PatternAnalyzer patternAnalyzer) {
    return new HydrationCheckWorker(context, params, hydrationEngine, waterRepository, settingsRepository, notificationHelper, reminderScorer, patternAnalyzer);
  }
}
