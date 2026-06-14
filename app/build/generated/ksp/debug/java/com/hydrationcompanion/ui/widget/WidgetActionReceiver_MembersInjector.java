package com.hydrationcompanion.ui.widget;

import com.hydrationcompanion.data.repository.WaterRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class WidgetActionReceiver_MembersInjector implements MembersInjector<WidgetActionReceiver> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  public WidgetActionReceiver_MembersInjector(Provider<WaterRepository> waterRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
  }

  public static MembersInjector<WidgetActionReceiver> create(
      Provider<WaterRepository> waterRepositoryProvider) {
    return new WidgetActionReceiver_MembersInjector(waterRepositoryProvider);
  }

  @Override
  public void injectMembers(WidgetActionReceiver instance) {
    injectWaterRepository(instance, waterRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.hydrationcompanion.ui.widget.WidgetActionReceiver.waterRepository")
  public static void injectWaterRepository(WidgetActionReceiver instance,
      WaterRepository waterRepository) {
    instance.waterRepository = waterRepository;
  }
}
