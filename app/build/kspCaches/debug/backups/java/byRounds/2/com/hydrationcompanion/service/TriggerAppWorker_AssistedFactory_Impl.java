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
public final class TriggerAppWorker_AssistedFactory_Impl implements TriggerAppWorker_AssistedFactory {
  private final TriggerAppWorker_Factory delegateFactory;

  TriggerAppWorker_AssistedFactory_Impl(TriggerAppWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public TriggerAppWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<TriggerAppWorker_AssistedFactory> create(
      TriggerAppWorker_Factory delegateFactory) {
    return InstanceFactory.create(new TriggerAppWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<TriggerAppWorker_AssistedFactory> createFactoryProvider(
      TriggerAppWorker_Factory delegateFactory) {
    return InstanceFactory.create(new TriggerAppWorker_AssistedFactory_Impl(delegateFactory));
  }
}
