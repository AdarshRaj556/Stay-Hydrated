package com.hydrationcompanion.di;

import com.hydrationcompanion.provider.CloudSyncProvider;
import com.hydrationcompanion.provider.stub.StubCloudSyncProvider;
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
public final class ProviderModule_ProvideCloudSyncProviderFactory implements Factory<CloudSyncProvider> {
  private final Provider<StubCloudSyncProvider> stubProvider;

  public ProviderModule_ProvideCloudSyncProviderFactory(
      Provider<StubCloudSyncProvider> stubProvider) {
    this.stubProvider = stubProvider;
  }

  @Override
  public CloudSyncProvider get() {
    return provideCloudSyncProvider(stubProvider.get());
  }

  public static ProviderModule_ProvideCloudSyncProviderFactory create(
      Provider<StubCloudSyncProvider> stubProvider) {
    return new ProviderModule_ProvideCloudSyncProviderFactory(stubProvider);
  }

  public static CloudSyncProvider provideCloudSyncProvider(StubCloudSyncProvider stub) {
    return Preconditions.checkNotNullFromProvides(ProviderModule.INSTANCE.provideCloudSyncProvider(stub));
  }
}
