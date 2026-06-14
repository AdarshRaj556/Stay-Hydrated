package com.hydrationcompanion.data.repository;

import com.hydrationcompanion.data.dao.BottleDao;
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
public final class BottleRepository_Factory implements Factory<BottleRepository> {
  private final Provider<BottleDao> daoProvider;

  public BottleRepository_Factory(Provider<BottleDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public BottleRepository get() {
    return newInstance(daoProvider.get());
  }

  public static BottleRepository_Factory create(Provider<BottleDao> daoProvider) {
    return new BottleRepository_Factory(daoProvider);
  }

  public static BottleRepository newInstance(BottleDao dao) {
    return new BottleRepository(dao);
  }
}
