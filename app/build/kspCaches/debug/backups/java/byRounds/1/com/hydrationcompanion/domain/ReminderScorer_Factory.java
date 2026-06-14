package com.hydrationcompanion.domain;

import com.hydrationcompanion.data.repository.PatternRepository;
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
public final class ReminderScorer_Factory implements Factory<ReminderScorer> {
  private final Provider<PatternRepository> patternRepositoryProvider;

  public ReminderScorer_Factory(Provider<PatternRepository> patternRepositoryProvider) {
    this.patternRepositoryProvider = patternRepositoryProvider;
  }

  @Override
  public ReminderScorer get() {
    return newInstance(patternRepositoryProvider.get());
  }

  public static ReminderScorer_Factory create(
      Provider<PatternRepository> patternRepositoryProvider) {
    return new ReminderScorer_Factory(patternRepositoryProvider);
  }

  public static ReminderScorer newInstance(PatternRepository patternRepository) {
    return new ReminderScorer(patternRepository);
  }
}
