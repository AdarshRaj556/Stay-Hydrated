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
public final class StubWeatherProvider_Factory implements Factory<StubWeatherProvider> {
  @Override
  public StubWeatherProvider get() {
    return newInstance();
  }

  public static StubWeatherProvider_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static StubWeatherProvider newInstance() {
    return new StubWeatherProvider();
  }

  private static final class InstanceHolder {
    private static final StubWeatherProvider_Factory INSTANCE = new StubWeatherProvider_Factory();
  }
}
