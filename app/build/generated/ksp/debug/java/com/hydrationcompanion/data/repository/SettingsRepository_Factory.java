package com.hydrationcompanion.data.repository;

import com.hydrationcompanion.data.dao.AppSettingsDao;
import com.hydrationcompanion.data.dao.ReminderHistoryDao;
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
public final class SettingsRepository_Factory implements Factory<SettingsRepository> {
  private final Provider<AppSettingsDao> settingsDaoProvider;

  private final Provider<ReminderHistoryDao> reminderHistoryDaoProvider;

  public SettingsRepository_Factory(Provider<AppSettingsDao> settingsDaoProvider,
      Provider<ReminderHistoryDao> reminderHistoryDaoProvider) {
    this.settingsDaoProvider = settingsDaoProvider;
    this.reminderHistoryDaoProvider = reminderHistoryDaoProvider;
  }

  @Override
  public SettingsRepository get() {
    return newInstance(settingsDaoProvider.get(), reminderHistoryDaoProvider.get());
  }

  public static SettingsRepository_Factory create(Provider<AppSettingsDao> settingsDaoProvider,
      Provider<ReminderHistoryDao> reminderHistoryDaoProvider) {
    return new SettingsRepository_Factory(settingsDaoProvider, reminderHistoryDaoProvider);
  }

  public static SettingsRepository newInstance(AppSettingsDao settingsDao,
      ReminderHistoryDao reminderHistoryDao) {
    return new SettingsRepository(settingsDao, reminderHistoryDao);
  }
}
