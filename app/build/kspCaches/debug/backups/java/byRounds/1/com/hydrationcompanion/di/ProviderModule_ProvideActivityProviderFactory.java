package com.hydrationcompanion.di;

import com.hydrationcompanion.provider.ActivityProvider;
import com.hydrationcompanion.provider.stub.StubActivityProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class ProviderModule_ProvideActivityProviderFactory implements Factory<ActivityProvider> {
  private final Provider<StubActivityProvider> stubProvider;

  public ProviderModule_ProvideActivityProviderFactory(
      Provider<StubActivityProvider> stubProvider) {
    this.stubProvider = stubProvider;
  }

  @Override
  public ActivityProvider get() {
    return provideActivityProvider(stubProvider.get());
  }

  public static ProviderModule_ProvideActivityProviderFactory create(
      Provider<StubActivityProvider> stubProvider) {
    return new ProviderModule_ProvideActivityProviderFactory(stubProvider);
  }

  public static ActivityProvider provideActivityProvider(StubActivityProvider stub) {
    return Preconditions.checkNotNullFromProvides(ProviderModule.INSTANCE.provideActivityProvider(stub));
  }
}
