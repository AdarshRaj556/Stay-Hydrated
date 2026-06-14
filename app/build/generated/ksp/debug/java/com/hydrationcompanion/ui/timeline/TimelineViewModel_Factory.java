package com.hydrationcompanion.ui.timeline;

import com.hydrationcompanion.data.repository.WaterRepository;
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
public final class TimelineViewModel_Factory implements Factory<TimelineViewModel> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  public TimelineViewModel_Factory(Provider<WaterRepository> waterRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
  }

  @Override
  public TimelineViewModel get() {
    return newInstance(waterRepositoryProvider.get());
  }

  public static TimelineViewModel_Factory create(
      Provider<WaterRepository> waterRepositoryProvider) {
    return new TimelineViewModel_Factory(waterRepositoryProvider);
  }

  public static TimelineViewModel newInstance(WaterRepository waterRepository) {
    return new TimelineViewModel(waterRepository);
  }
}
