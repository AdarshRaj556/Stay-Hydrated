package com.hydrationcompanion.service;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class HydrationCheckWorker_AssistedFactory_Impl implements HydrationCheckWorker_AssistedFactory {
  private final HydrationCheckWorker_Factory delegateFactory;

  HydrationCheckWorker_AssistedFactory_Impl(HydrationCheckWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public HydrationCheckWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<HydrationCheckWorker_AssistedFactory> create(
      HydrationCheckWorker_Factory delegateFactory) {
    return InstanceFactory.create(new HydrationCheckWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<HydrationCheckWorker_AssistedFactory> createFactoryProvider(
      HydrationCheckWorker_Factory delegateFactory) {
    return InstanceFactory.create(new HydrationCheckWorker_AssistedFactory_Impl(delegateFactory));
  }
}
