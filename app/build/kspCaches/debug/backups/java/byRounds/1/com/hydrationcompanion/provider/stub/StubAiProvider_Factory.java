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
public final class StubAiProvider_Factory implements Factory<StubAiProvider> {
  @Override
  public StubAiProvider get() {
    return newInstance();
  }

  public static StubAiProvider_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static StubAiProvider newInstance() {
    return new StubAiProvider();
  }

  private static final class InstanceHolder {
    private static final StubAiProvider_Factory INSTANCE = new StubAiProvider_Factory();
  }
}
