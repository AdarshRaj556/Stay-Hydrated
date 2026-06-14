package com.hydrationcompanion.di;

import com.hydrationcompanion.provider.WeatherProvider;
import com.hydrationcompanion.provider.stub.StubWeatherProvider;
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
public final class ProviderModule_ProvideWeatherProviderFactory implements Factory<WeatherProvider> {
  private final Provider<StubWeatherProvider> stubProvider;

  public ProviderModule_ProvideWeatherProviderFactory(Provider<StubWeatherProvider> stubProvider) {
    this.stubProvider = stubProvider;
  }

  @Override
  public WeatherProvider get() {
    return provideWeatherProvider(stubProvider.get());
  }

  public static ProviderModule_ProvideWeatherProviderFactory create(
      Provider<StubWeatherProvider> stubProvider) {
    return new ProviderModule_ProvideWeatherProviderFactory(stubProvider);
  }

  public static WeatherProvider provideWeatherProvider(StubWeatherProvider stub) {
    return Preconditions.checkNotNullFromProvides(ProviderModule.INSTANCE.provideWeatherProvider(stub));
  }
}
