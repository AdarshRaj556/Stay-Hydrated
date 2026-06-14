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
public final class NotificationActionReceiver_MembersInjector implements MembersInjector<NotificationActionReceiver> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<NotificationHelper> notificationHelperProvider;

  private final Provider<PendingLogEvent> pendingLogEventProvider;

  public NotificationActionReceiver_MembersInjector(
      Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<PendingLogEvent> pendingLogEventProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.notificationHelperProvider = notificationHelperProvider;
    this.pendingLogEventProvider = pendingLogEventProvider;
  }

  public static MembersInjector<NotificationActionReceiver> create(
      Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<PendingLogEvent> pendingLogEventProvider) {
    return new NotificationActionReceiver_MembersInjector(waterRepositoryProvider, settingsRepositoryProvider, notificationHelperProvider, pendingLogEventProvider);
  }

  @Override
  public void injectMembers(NotificationActionReceiver instance) {
    injectWaterRepository(instance, waterRepositoryProvider.get());
    injectSettingsRepository(instance, settingsRepositoryProvider.get());
    injectNotificationHelper(instance, notificationHelperProvider.get());
    injectPendingLogEvent(instance, pendingLogEventProvider.get());
  }

  @InjectedFieldSignature("com.hydrationcompanion.service.NotificationActionReceiver.waterRepository")
  public static void injectWaterRepository(NotificationActionReceiver instance,
      WaterRepository waterRepository) {
    instance.waterRepository = waterRepository;
  }

  @InjectedFieldSignature("com.hydrationcompanion.service.NotificationActionReceiver.settingsRepository")
  public static void injectSettingsRepository(NotificationActionReceiver instance,
      SettingsRepository settingsRepository) {
    instance.settingsRepository = settingsRepository;
  }

  @InjectedFieldSignature("com.hydrationcompanion.service.NotificationActionReceiver.notificationHelper")
  public static void injectNotificationHelper(NotificationActionReceiver instance,
      NotificationHelper notificationHelper) {
    instance.notificationHelper = notificationHelper;
  }

  @InjectedFieldSignature("com.hydrationcompanion.service.NotificationActionReceiver.pendingLogEvent")
  public static void injectPendingLogEvent(NotificationActionReceiver instance,
      PendingLogEvent pendingLogEvent) {
    instance.pendingLogEvent = pendingLogEvent;
  }
}
