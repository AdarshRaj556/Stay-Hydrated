package com.hydrationcompanion;

import androidx.hilt.work.HiltWorkerFactory;
import com.hydrationcompanion.data.repository.BottleRepository;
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
public final class HydrationApp_MembersInjector implements MembersInjector<HydrationApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  private final Provider<BottleRepository> bottleRepositoryProvider;

  public HydrationApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider,
      Provider<BottleRepository> bottleRepositoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
    this.bottleRepositoryProvider = bottleRepositoryProvider;
  }

  public static MembersInjector<HydrationApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider,
      Provider<BottleRepository> bottleRepositoryProvider) {
    return new HydrationApp_MembersInjector(workerFactoryProvider, bottleRepositoryProvider);
  }

  @Override
  public void injectMembers(HydrationApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
    injectBottleRepository(instance, bottleRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.hydrationcompanion.HydrationApp.workerFactory")
  public static void injectWorkerFactory(HydrationApp instance, HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }

  @InjectedFieldSignature("com.hydrationcompanion.HydrationApp.bottleRepository")
  public static void injectBottleRepository(HydrationApp instance,
      BottleRepository bottleRepository) {
    instance.bottleRepository = bottleRepository;
  }
}
