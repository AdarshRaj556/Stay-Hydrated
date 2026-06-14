package com.hydrationcompanion.di;

import com.hydrationcompanion.data.dao.BottleDao;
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
public final class DatabaseModule_ProvideBottleDaoFactory implements Factory<BottleDao> {
  private final Provider<HydrationDatabase> dbProvider;

  public DatabaseModule_ProvideBottleDaoFactory(Provider<HydrationDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public BottleDao get() {
    return provideBottleDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideBottleDaoFactory create(
      Provider<HydrationDatabase> dbProvider) {
    return new DatabaseModule_ProvideBottleDaoFactory(dbProvider);
  }

  public static BottleDao provideBottleDao(HydrationDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideBottleDao(db));
  }
}
