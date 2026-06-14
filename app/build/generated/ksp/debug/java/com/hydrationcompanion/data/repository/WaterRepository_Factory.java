package com.hydrationcompanion.data.repository;

import com.hydrationcompanion.data.dao.WaterEntryDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class WaterRepository_Factory implements Factory<WaterRepository> {
  private final Provider<WaterEntryDao> daoProvider;

  public WaterRepository_Factory(Provider<WaterEntryDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public WaterRepository get() {
    return newInstance(daoProvider.get());
  }

  public static WaterRepository_Factory create(Provider<WaterEntryDao> daoProvider) {
    return new WaterRepository_Factory(daoProvider);
  }

  public static WaterRepository newInstance(WaterEntryDao dao) {
    return new WaterRepository(dao);
  }
}
