package com.hydrationcompanion.service;

import androidx.hilt.work.WorkerAssistedFactory;
import androidx.work.ListenableWorker;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.codegen.OriginatingElement;
import dagger.hilt.components.SingletonComponent;
import dagger.multibindings.IntoMap;
import dagger.multibindings.StringKey;
import javax.annotation.processing.Generated;

@Generated("androidx.hilt.AndroidXHiltProcessor")
@Module
@InstallIn(SingletonComponent.class)
@OriginatingElement(
    topLevelClass = HydrationCheckWorker.class
)
public interface HydrationCheckWorker_HiltModule {
  @Binds
  @IntoMap
  @StringKey("com.hydrationcompanion.service.HydrationCheckWorker")
  WorkerAssistedFactory<? extends ListenableWorker> bind(
      HydrationCheckWorker_AssistedFactory factory);
}
