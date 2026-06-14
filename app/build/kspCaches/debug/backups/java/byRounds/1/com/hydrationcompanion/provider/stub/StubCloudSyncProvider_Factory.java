package com.hydrationcompanion.provider.stub;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class StubCloudSyncProvider_Factory implements Factory<StubCloudSyncProvider> {
  @Override
  public StubCloudSyncProvider get() {
    return newInstance();
  }

  public static StubCloudSyncProvider_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static StubCloudSyncProvider newInstance() {
    return new StubCloudSyncProvider();
  }

  private static final class InstanceHolder {
    private static final StubCloudSyncProvider_Factory INSTANCE = new StubCloudSyncProvider_Factory();
  }
}
