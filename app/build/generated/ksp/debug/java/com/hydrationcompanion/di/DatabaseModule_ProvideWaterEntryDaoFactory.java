package com.hydrationcompanion.di;

import com.hydrationcompanion.data.dao.WaterEntryDao;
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
public final class DatabaseModule_ProvideWaterEntryDaoFactory implements Factory<WaterEntryDao> {
  private final Provider<HydrationDatabase> dbProvider;

  public DatabaseModule_ProvideWaterEntryDaoFactory(Provider<HydrationDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public WaterEntryDao get() {
    return provideWaterEntryDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideWaterEntryDaoFactory create(
      Provider<HydrationDatabase> dbProvider) {
    return new DatabaseModule_ProvideWaterEntryDaoFactory(dbProvider);
  }

  public static WaterEntryDao provideWaterEntryDao(HydrationDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideWaterEntryDao(db));
  }
}
