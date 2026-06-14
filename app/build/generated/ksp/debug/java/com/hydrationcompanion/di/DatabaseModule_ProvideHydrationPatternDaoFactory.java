package com.hydrationcompanion.di;

import com.hydrationcompanion.data.dao.HydrationPatternDao;
import com.hydrationcompanion.data.db.HydrationDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideHydrationPatternDaoFactory implements Factory<HydrationPatternDao> {
  private final Provider<HydrationDatabase> dbProvider;

  public DatabaseModule_ProvideHydrationPatternDaoFactory(Provider<HydrationDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public HydrationPatternDao get() {
    return provideHydrationPatternDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideHydrationPatternDaoFactory create(
      Provider<HydrationDatabase> dbProvider) {
    return new DatabaseModule_ProvideHydrationPatternDaoFactory(dbProvider);
  }

  public static HydrationPatternDao provideHydrationPatternDao(HydrationDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideHydrationPatternDao(db));
  }
}
