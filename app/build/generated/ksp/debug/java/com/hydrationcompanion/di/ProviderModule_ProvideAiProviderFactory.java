package com.hydrationcompanion.di;

import com.hydrationcompanion.provider.AiRecommendationProvider;
import com.hydrationcompanion.provider.stub.StubAiProvider;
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
public final class ProviderModule_ProvideAiProviderFactory implements Factory<AiRecommendationProvider> {
  private final Provider<StubAiProvider> stubProvider;

  public ProviderModule_ProvideAiProviderFactory(Provider<StubAiProvider> stubProvider) {
    this.stubProvider = stubProvider;
  }

  @Override
  public AiRecommendationProvider get() {
    return provideAiProvider(stubProvider.get());
  }

  public static ProviderModule_ProvideAiProviderFactory create(
      Provider<StubAiProvider> stubProvider) {
    return new ProviderModule_ProvideAiProviderFactory(stubProvider);
  }

  public static AiRecommendationProvider provideAiProvider(StubAiProvider stub) {
    return Preconditions.checkNotNullFromProvides(ProviderModule.INSTANCE.provideAiProvider(stub));
  }
}
