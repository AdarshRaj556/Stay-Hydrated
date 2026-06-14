package com.hydrationcompanion.service;

import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.data.repository.WaterRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class ScreenUnlockReceiver_MembersInjector implements MembersInjector<ScreenUnlockReceiver> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<NotificationHelper> notificationHelperProvider;

  public ScreenUnlockReceiver_MembersInjector(
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<WaterRepository> waterRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.notificationHelperProvider = notificationHelperProvider;
  }

  public static MembersInjector<ScreenUnlockReceiver> create(
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<WaterRepository> waterRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider) {
    return new ScreenUnlockReceiver_MembersInjector(settingsRepositoryProvider, waterRepositoryProvider, notificationHelperProvider);
  }

  @Override
  public void injectMembers(ScreenUnlockReceiver instance) {
    injectSettingsRepository(instance, settingsRepositoryProvider.get());
    injectWaterRepository(instance, waterRepositoryProvider.get());
    injectNotificationHelper(instance, notificationHelperProvider.get());
  }

  @InjectedFieldSignature("com.hydrationcompanion.service.ScreenUnlockReceiver.settingsRepository")
  public static void injectSettingsRepository(ScreenUnlockReceiver instance,
      SettingsRepository settingsRepository) {
    instance.settingsRepository = settingsRepository;
  }

  @InjectedFieldSignature("com.hydrationcompanion.service.ScreenUnlockReceiver.waterRepository")
  public static void injectWaterRepository(ScreenUnlockReceiver instance,
      WaterRepository waterRepository) {
    instance.waterRepository = waterRepository;
  }

  @InjectedFieldSignature("com.hydrationcompanion.service.ScreenUnlockReceiver.notificationHelper")
  public static void injectNotificationHelper(ScreenUnlockReceiver instance,
      NotificationHelper notificationHelper) {
    instance.notificationHelper = notificationHelper;
  }
}
