package com.hydrationcompanion.domain;

import com.hydrationcompanion.data.repository.PatternRepository;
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
public final class PatternAnalyzer_Factory implements Factory<PatternAnalyzer> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<PatternRepository> patternRepositoryProvider;

  public PatternAnalyzer_Factory(Provider<WaterRepository> waterRepositoryProvider,
      Provider<PatternRepository> patternRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.patternRepositoryProvider = patternRepositoryProvider;
  }

  @Override
  public PatternAnalyzer get() {
    return newInstance(waterRepositoryProvider.get(), patternRepositoryProvider.get());
  }

  public static PatternAnalyzer_Factory create(Provider<WaterRepository> waterRepositoryProvider,
      Provider<PatternRepository> patternRepositoryProvider) {
    return new PatternAnalyzer_Factory(waterRepositoryProvider, patternRepositoryProvider);
  }

  public static PatternAnalyzer newInstance(WaterRepository waterRepository,
      PatternRepository patternRepository) {
    return new PatternAnalyzer(waterRepository, patternRepository);
  }
}
