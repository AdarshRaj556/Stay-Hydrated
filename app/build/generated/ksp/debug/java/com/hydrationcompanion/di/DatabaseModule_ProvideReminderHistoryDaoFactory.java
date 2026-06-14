package com.hydrationcompanion.di;

import com.hydrationcompanion.data.dao.ReminderHistoryDao;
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
public final class DatabaseModule_ProvideReminderHistoryDaoFactory implements Factory<ReminderHistoryDao> {
  private final Provider<HydrationDatabase> dbProvider;

  public DatabaseModule_ProvideReminderHistoryDaoFactory(Provider<HydrationDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ReminderHistoryDao get() {
    return provideReminderHistoryDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideReminderHistoryDaoFactory create(
      Provider<HydrationDatabase> dbProvider) {
    return new DatabaseModule_ProvideReminderHistoryDaoFactory(dbProvider);
  }

  public static ReminderHistoryDao provideReminderHistoryDao(HydrationDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideReminderHistoryDao(db));
  }
}
