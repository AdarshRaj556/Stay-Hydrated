package com.hydrationcompanion.service;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class PendingLogEvent_Factory implements Factory<PendingLogEvent> {
  @Override
  public PendingLogEvent get() {
    return newInstance();
  }

  public static PendingLogEvent_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static PendingLogEvent newInstance() {
    return new PendingLogEvent();
  }

  private static final class InstanceHolder {
    private static final PendingLogEvent_Factory INSTANCE = new PendingLogEvent_Factory();
  }
}
