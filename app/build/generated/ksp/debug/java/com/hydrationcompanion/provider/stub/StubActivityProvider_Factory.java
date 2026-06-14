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
public final class StubActivityProvider_Factory implements Factory<StubActivityProvider> {
  @Override
  public StubActivityProvider get() {
    return newInstance();
  }

  public static StubActivityProvider_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static StubActivityProvider newInstance() {
    return new StubActivityProvider();
  }

  private static final class InstanceHolder {
    private static final StubActivityProvider_Factory INSTANCE = new StubActivityProvider_Factory();
  }
}
