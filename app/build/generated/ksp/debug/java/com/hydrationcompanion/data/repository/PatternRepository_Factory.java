package com.hydrationcompanion.data.repository;

import com.hydrationcompanion.data.dao.HydrationPatternDao;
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
public final class PatternRepository_Factory implements Factory<PatternRepository> {
  private final Provider<HydrationPatternDao> daoProvider;

  public PatternRepository_Factory(Provider<HydrationPatternDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public PatternRepository get() {
    return newInstance(daoProvider.get());
  }

  public static PatternRepository_Factory create(Provider<HydrationPatternDao> daoProvider) {
    return new PatternRepository_Factory(daoProvider);
  }

  public static PatternRepository newInstance(HydrationPatternDao dao) {
    return new PatternRepository(dao);
  }
}
