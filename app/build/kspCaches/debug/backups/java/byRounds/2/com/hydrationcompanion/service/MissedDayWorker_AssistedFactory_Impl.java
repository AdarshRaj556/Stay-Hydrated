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
public final class MissedDayWorker_AssistedFactory_Impl implements MissedDayWorker_AssistedFactory {
  private final MissedDayWorker_Factory delegateFactory;

  MissedDayWorker_AssistedFactory_Impl(MissedDayWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public MissedDayWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<MissedDayWorker_AssistedFactory> create(
      MissedDayWorker_Factory delegateFactory) {
    return InstanceFactory.create(new MissedDayWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<MissedDayWorker_AssistedFactory> createFactoryProvider(
      MissedDayWorker_Factory delegateFactory) {
    return InstanceFactory.create(new MissedDayWorker_AssistedFactory_Impl(delegateFactory));
  }
}
