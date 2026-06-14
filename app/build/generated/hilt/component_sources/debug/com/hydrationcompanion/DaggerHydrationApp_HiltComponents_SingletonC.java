package com.hydrationcompanion;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.hydrationcompanion.data.dao.AppSettingsDao;
import com.hydrationcompanion.data.dao.BottleDao;
import com.hydrationcompanion.data.dao.HydrationPatternDao;
import com.hydrationcompanion.data.dao.ReminderHistoryDao;
import com.hydrationcompanion.data.dao.WaterEntryDao;
import com.hydrationcompanion.data.db.HydrationDatabase;
import com.hydrationcompanion.data.repository.BottleRepository;
import com.hydrationcompanion.data.repository.PatternRepository;
import com.hydrationcompanion.data.repository.SettingsRepository;
import com.hydrationcompanion.data.repository.WaterRepository;
import com.hydrationcompanion.di.DatabaseModule_ProvideAppSettingsDaoFactory;
import com.hydrationcompanion.di.DatabaseModule_ProvideBottleDaoFactory;
import com.hydrationcompanion.di.DatabaseModule_ProvideDatabaseFactory;
import com.hydrationcompanion.di.DatabaseModule_ProvideHydrationPatternDaoFactory;
import com.hydrationcompanion.di.DatabaseModule_ProvideReminderHistoryDaoFactory;
import com.hydrationcompanion.di.DatabaseModule_ProvideWaterEntryDaoFactory;
import com.hydrationcompanion.domain.HydrationEngine;
import com.hydrationcompanion.domain.PatternAnalyzer;
import com.hydrationcompanion.domain.ReminderScorer;
import com.hydrationcompanion.service.ExportHelper;
import com.hydrationcompanion.service.HydrationCheckWorker;
import com.hydrationcompanion.service.HydrationCheckWorker_AssistedFactory;
import com.hydrationcompanion.service.MissedDayWorker;
import com.hydrationcompanion.service.MissedDayWorker_AssistedFactory;
import com.hydrationcompanion.service.NotificationActionReceiver;
import com.hydrationcompanion.service.NotificationActionReceiver_MembersInjector;
import com.hydrationcompanion.service.NotificationHelper;
import com.hydrationcompanion.service.PendingLogEvent;
import com.hydrationcompanion.service.ScreenUnlockReceiver;
import com.hydrationcompanion.service.ScreenUnlockReceiver_MembersInjector;
import com.hydrationcompanion.service.TriggerAppWorker;
import com.hydrationcompanion.service.TriggerAppWorker_AssistedFactory;
import com.hydrationcompanion.service.WorkerScheduler;
import com.hydrationcompanion.ui.bottles.BottleManagerViewModel;
import com.hydrationcompanion.ui.bottles.BottleManagerViewModel_HiltModules;
import com.hydrationcompanion.ui.home.HomeViewModel;
import com.hydrationcompanion.ui.home.HomeViewModel_HiltModules;
import com.hydrationcompanion.ui.onboarding.OnboardingViewModel;
import com.hydrationcompanion.ui.onboarding.OnboardingViewModel_HiltModules;
import com.hydrationcompanion.ui.settings.SettingsViewModel;
import com.hydrationcompanion.ui.settings.SettingsViewModel_HiltModules;
import com.hydrationcompanion.ui.stats.StatsViewModel;
import com.hydrationcompanion.ui.stats.StatsViewModel_HiltModules;
import com.hydrationcompanion.ui.timeline.TimelineViewModel;
import com.hydrationcompanion.ui.timeline.TimelineViewModel_HiltModules;
import com.hydrationcompanion.ui.widget.WidgetActionReceiver;
import com.hydrationcompanion.ui.widget.WidgetActionReceiver_MembersInjector;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerHydrationApp_HiltComponents_SingletonC {
  private DaggerHydrationApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public HydrationApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements HydrationApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public HydrationApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements HydrationApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public HydrationApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements HydrationApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public HydrationApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements HydrationApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public HydrationApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements HydrationApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public HydrationApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements HydrationApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public HydrationApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements HydrationApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public HydrationApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends HydrationApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends HydrationApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends HydrationApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends HydrationApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(6).put(LazyClassKeyProvider.com_hydrationcompanion_ui_bottles_BottleManagerViewModel, BottleManagerViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_hydrationcompanion_ui_home_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_hydrationcompanion_ui_onboarding_OnboardingViewModel, OnboardingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_hydrationcompanion_ui_settings_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_hydrationcompanion_ui_stats_StatsViewModel, StatsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_hydrationcompanion_ui_timeline_TimelineViewModel, TimelineViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectSettingsRepository(instance, singletonCImpl.settingsRepositoryProvider.get());
      MainActivity_MembersInjector.injectWorkerScheduler(instance, singletonCImpl.workerSchedulerProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_hydrationcompanion_ui_timeline_TimelineViewModel = "com.hydrationcompanion.ui.timeline.TimelineViewModel";

      static String com_hydrationcompanion_ui_bottles_BottleManagerViewModel = "com.hydrationcompanion.ui.bottles.BottleManagerViewModel";

      static String com_hydrationcompanion_ui_stats_StatsViewModel = "com.hydrationcompanion.ui.stats.StatsViewModel";

      static String com_hydrationcompanion_ui_onboarding_OnboardingViewModel = "com.hydrationcompanion.ui.onboarding.OnboardingViewModel";

      static String com_hydrationcompanion_ui_home_HomeViewModel = "com.hydrationcompanion.ui.home.HomeViewModel";

      static String com_hydrationcompanion_ui_settings_SettingsViewModel = "com.hydrationcompanion.ui.settings.SettingsViewModel";

      @KeepFieldType
      TimelineViewModel com_hydrationcompanion_ui_timeline_TimelineViewModel2;

      @KeepFieldType
      BottleManagerViewModel com_hydrationcompanion_ui_bottles_BottleManagerViewModel2;

      @KeepFieldType
      StatsViewModel com_hydrationcompanion_ui_stats_StatsViewModel2;

      @KeepFieldType
      OnboardingViewModel com_hydrationcompanion_ui_onboarding_OnboardingViewModel2;

      @KeepFieldType
      HomeViewModel com_hydrationcompanion_ui_home_HomeViewModel2;

      @KeepFieldType
      SettingsViewModel com_hydrationcompanion_ui_settings_SettingsViewModel2;
    }
  }

  private static final class ViewModelCImpl extends HydrationApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<BottleManagerViewModel> bottleManagerViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<StatsViewModel> statsViewModelProvider;

    private Provider<TimelineViewModel> timelineViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.bottleManagerViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.statsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.timelineViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(6).put(LazyClassKeyProvider.com_hydrationcompanion_ui_bottles_BottleManagerViewModel, ((Provider) bottleManagerViewModelProvider)).put(LazyClassKeyProvider.com_hydrationcompanion_ui_home_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_hydrationcompanion_ui_onboarding_OnboardingViewModel, ((Provider) onboardingViewModelProvider)).put(LazyClassKeyProvider.com_hydrationcompanion_ui_settings_SettingsViewModel, ((Provider) settingsViewModelProvider)).put(LazyClassKeyProvider.com_hydrationcompanion_ui_stats_StatsViewModel, ((Provider) statsViewModelProvider)).put(LazyClassKeyProvider.com_hydrationcompanion_ui_timeline_TimelineViewModel, ((Provider) timelineViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_hydrationcompanion_ui_bottles_BottleManagerViewModel = "com.hydrationcompanion.ui.bottles.BottleManagerViewModel";

      static String com_hydrationcompanion_ui_onboarding_OnboardingViewModel = "com.hydrationcompanion.ui.onboarding.OnboardingViewModel";

      static String com_hydrationcompanion_ui_home_HomeViewModel = "com.hydrationcompanion.ui.home.HomeViewModel";

      static String com_hydrationcompanion_ui_settings_SettingsViewModel = "com.hydrationcompanion.ui.settings.SettingsViewModel";

      static String com_hydrationcompanion_ui_stats_StatsViewModel = "com.hydrationcompanion.ui.stats.StatsViewModel";

      static String com_hydrationcompanion_ui_timeline_TimelineViewModel = "com.hydrationcompanion.ui.timeline.TimelineViewModel";

      @KeepFieldType
      BottleManagerViewModel com_hydrationcompanion_ui_bottles_BottleManagerViewModel2;

      @KeepFieldType
      OnboardingViewModel com_hydrationcompanion_ui_onboarding_OnboardingViewModel2;

      @KeepFieldType
      HomeViewModel com_hydrationcompanion_ui_home_HomeViewModel2;

      @KeepFieldType
      SettingsViewModel com_hydrationcompanion_ui_settings_SettingsViewModel2;

      @KeepFieldType
      StatsViewModel com_hydrationcompanion_ui_stats_StatsViewModel2;

      @KeepFieldType
      TimelineViewModel com_hydrationcompanion_ui_timeline_TimelineViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.hydrationcompanion.ui.bottles.BottleManagerViewModel 
          return (T) new BottleManagerViewModel(singletonCImpl.bottleRepositoryProvider.get(), singletonCImpl.settingsRepositoryProvider.get());

          case 1: // com.hydrationcompanion.ui.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.waterRepositoryProvider.get(), singletonCImpl.settingsRepositoryProvider.get(), singletonCImpl.bottleRepositoryProvider.get(), singletonCImpl.hydrationEngineProvider.get(), singletonCImpl.pendingLogEventProvider.get());

          case 2: // com.hydrationcompanion.ui.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.settingsRepositoryProvider.get(), singletonCImpl.workerSchedulerProvider.get());

          case 3: // com.hydrationcompanion.ui.settings.SettingsViewModel 
          return (T) new SettingsViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.settingsRepositoryProvider.get(), singletonCImpl.patternRepositoryProvider.get(), singletonCImpl.workerSchedulerProvider.get(), singletonCImpl.exportHelperProvider.get());

          case 4: // com.hydrationcompanion.ui.stats.StatsViewModel 
          return (T) new StatsViewModel(singletonCImpl.waterRepositoryProvider.get(), singletonCImpl.settingsRepositoryProvider.get(), singletonCImpl.patternRepositoryProvider.get());

          case 5: // com.hydrationcompanion.ui.timeline.TimelineViewModel 
          return (T) new TimelineViewModel(singletonCImpl.waterRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends HydrationApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends HydrationApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends HydrationApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<HydrationDatabase> provideDatabaseProvider;

    private Provider<WaterRepository> waterRepositoryProvider;

    private Provider<SettingsRepository> settingsRepositoryProvider;

    private Provider<PatternRepository> patternRepositoryProvider;

    private Provider<HydrationEngine> hydrationEngineProvider;

    private Provider<NotificationHelper> notificationHelperProvider;

    private Provider<ReminderScorer> reminderScorerProvider;

    private Provider<PatternAnalyzer> patternAnalyzerProvider;

    private Provider<HydrationCheckWorker_AssistedFactory> hydrationCheckWorker_AssistedFactoryProvider;

    private Provider<MissedDayWorker_AssistedFactory> missedDayWorker_AssistedFactoryProvider;

    private Provider<TriggerAppWorker_AssistedFactory> triggerAppWorker_AssistedFactoryProvider;

    private Provider<BottleRepository> bottleRepositoryProvider;

    private Provider<PendingLogEvent> pendingLogEventProvider;

    private Provider<WorkerScheduler> workerSchedulerProvider;

    private Provider<ExportHelper> exportHelperProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private WaterEntryDao waterEntryDao() {
      return DatabaseModule_ProvideWaterEntryDaoFactory.provideWaterEntryDao(provideDatabaseProvider.get());
    }

    private AppSettingsDao appSettingsDao() {
      return DatabaseModule_ProvideAppSettingsDaoFactory.provideAppSettingsDao(provideDatabaseProvider.get());
    }

    private ReminderHistoryDao reminderHistoryDao() {
      return DatabaseModule_ProvideReminderHistoryDaoFactory.provideReminderHistoryDao(provideDatabaseProvider.get());
    }

    private HydrationPatternDao hydrationPatternDao() {
      return DatabaseModule_ProvideHydrationPatternDaoFactory.provideHydrationPatternDao(provideDatabaseProvider.get());
    }

    private Map<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>> mapOfStringAndProviderOfWorkerAssistedFactoryOf(
        ) {
      return MapBuilder.<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>>newMapBuilder(3).put("com.hydrationcompanion.service.HydrationCheckWorker", ((Provider) hydrationCheckWorker_AssistedFactoryProvider)).put("com.hydrationcompanion.service.MissedDayWorker", ((Provider) missedDayWorker_AssistedFactoryProvider)).put("com.hydrationcompanion.service.TriggerAppWorker", ((Provider) triggerAppWorker_AssistedFactoryProvider)).build();
    }

    private HiltWorkerFactory hiltWorkerFactory() {
      return WorkerFactoryModule_ProvideFactoryFactory.provideFactory(mapOfStringAndProviderOfWorkerAssistedFactoryOf());
    }

    private BottleDao bottleDao() {
      return DatabaseModule_ProvideBottleDaoFactory.provideBottleDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<HydrationDatabase>(singletonCImpl, 3));
      this.waterRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<WaterRepository>(singletonCImpl, 2));
      this.settingsRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SettingsRepository>(singletonCImpl, 4));
      this.patternRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<PatternRepository>(singletonCImpl, 5));
      this.hydrationEngineProvider = DoubleCheck.provider(new SwitchingProvider<HydrationEngine>(singletonCImpl, 1));
      this.notificationHelperProvider = DoubleCheck.provider(new SwitchingProvider<NotificationHelper>(singletonCImpl, 6));
      this.reminderScorerProvider = DoubleCheck.provider(new SwitchingProvider<ReminderScorer>(singletonCImpl, 7));
      this.patternAnalyzerProvider = DoubleCheck.provider(new SwitchingProvider<PatternAnalyzer>(singletonCImpl, 8));
      this.hydrationCheckWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<HydrationCheckWorker_AssistedFactory>(singletonCImpl, 0));
      this.missedDayWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<MissedDayWorker_AssistedFactory>(singletonCImpl, 9));
      this.triggerAppWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<TriggerAppWorker_AssistedFactory>(singletonCImpl, 10));
      this.bottleRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<BottleRepository>(singletonCImpl, 11));
      this.pendingLogEventProvider = DoubleCheck.provider(new SwitchingProvider<PendingLogEvent>(singletonCImpl, 12));
      this.workerSchedulerProvider = DoubleCheck.provider(new SwitchingProvider<WorkerScheduler>(singletonCImpl, 13));
      this.exportHelperProvider = DoubleCheck.provider(new SwitchingProvider<ExportHelper>(singletonCImpl, 14));
    }

    @Override
    public void injectHydrationApp(HydrationApp hydrationApp) {
      injectHydrationApp2(hydrationApp);
    }

    @Override
    public void injectNotificationActionReceiver(
        NotificationActionReceiver notificationActionReceiver) {
      injectNotificationActionReceiver2(notificationActionReceiver);
    }

    @Override
    public void injectScreenUnlockReceiver(ScreenUnlockReceiver screenUnlockReceiver) {
      injectScreenUnlockReceiver2(screenUnlockReceiver);
    }

    @Override
    public void injectWidgetActionReceiver(WidgetActionReceiver widgetActionReceiver) {
      injectWidgetActionReceiver2(widgetActionReceiver);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private HydrationApp injectHydrationApp2(HydrationApp instance) {
      HydrationApp_MembersInjector.injectWorkerFactory(instance, hiltWorkerFactory());
      HydrationApp_MembersInjector.injectBottleRepository(instance, bottleRepositoryProvider.get());
      return instance;
    }

    private NotificationActionReceiver injectNotificationActionReceiver2(
        NotificationActionReceiver instance2) {
      NotificationActionReceiver_MembersInjector.injectWaterRepository(instance2, waterRepositoryProvider.get());
      NotificationActionReceiver_MembersInjector.injectSettingsRepository(instance2, settingsRepositoryProvider.get());
      NotificationActionReceiver_MembersInjector.injectNotificationHelper(instance2, notificationHelperProvider.get());
      NotificationActionReceiver_MembersInjector.injectPendingLogEvent(instance2, pendingLogEventProvider.get());
      return instance2;
    }

    private ScreenUnlockReceiver injectScreenUnlockReceiver2(ScreenUnlockReceiver instance3) {
      ScreenUnlockReceiver_MembersInjector.injectSettingsRepository(instance3, settingsRepositoryProvider.get());
      ScreenUnlockReceiver_MembersInjector.injectWaterRepository(instance3, waterRepositoryProvider.get());
      ScreenUnlockReceiver_MembersInjector.injectNotificationHelper(instance3, notificationHelperProvider.get());
      return instance3;
    }

    private WidgetActionReceiver injectWidgetActionReceiver2(WidgetActionReceiver instance4) {
      WidgetActionReceiver_MembersInjector.injectWaterRepository(instance4, waterRepositoryProvider.get());
      return instance4;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.hydrationcompanion.service.HydrationCheckWorker_AssistedFactory 
          return (T) new HydrationCheckWorker_AssistedFactory() {
            @Override
            public HydrationCheckWorker create(Context context, WorkerParameters params) {
              return new HydrationCheckWorker(context, params, singletonCImpl.hydrationEngineProvider.get(), singletonCImpl.waterRepositoryProvider.get(), singletonCImpl.settingsRepositoryProvider.get(), singletonCImpl.notificationHelperProvider.get(), singletonCImpl.reminderScorerProvider.get(), singletonCImpl.patternAnalyzerProvider.get());
            }
          };

          case 1: // com.hydrationcompanion.domain.HydrationEngine 
          return (T) new HydrationEngine(singletonCImpl.waterRepositoryProvider.get(), singletonCImpl.settingsRepositoryProvider.get(), singletonCImpl.patternRepositoryProvider.get());

          case 2: // com.hydrationcompanion.data.repository.WaterRepository 
          return (T) new WaterRepository(singletonCImpl.waterEntryDao());

          case 3: // com.hydrationcompanion.data.db.HydrationDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.hydrationcompanion.data.repository.SettingsRepository 
          return (T) new SettingsRepository(singletonCImpl.appSettingsDao(), singletonCImpl.reminderHistoryDao());

          case 5: // com.hydrationcompanion.data.repository.PatternRepository 
          return (T) new PatternRepository(singletonCImpl.hydrationPatternDao());

          case 6: // com.hydrationcompanion.service.NotificationHelper 
          return (T) new NotificationHelper(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 7: // com.hydrationcompanion.domain.ReminderScorer 
          return (T) new ReminderScorer(singletonCImpl.patternRepositoryProvider.get());

          case 8: // com.hydrationcompanion.domain.PatternAnalyzer 
          return (T) new PatternAnalyzer(singletonCImpl.waterRepositoryProvider.get(), singletonCImpl.patternRepositoryProvider.get());

          case 9: // com.hydrationcompanion.service.MissedDayWorker_AssistedFactory 
          return (T) new MissedDayWorker_AssistedFactory() {
            @Override
            public MissedDayWorker create(Context context2, WorkerParameters params2) {
              return new MissedDayWorker(context2, params2, singletonCImpl.waterRepositoryProvider.get(), singletonCImpl.settingsRepositoryProvider.get(), singletonCImpl.notificationHelperProvider.get());
            }
          };

          case 10: // com.hydrationcompanion.service.TriggerAppWorker_AssistedFactory 
          return (T) new TriggerAppWorker_AssistedFactory() {
            @Override
            public TriggerAppWorker create(Context context3, WorkerParameters params3) {
              return new TriggerAppWorker(context3, params3, singletonCImpl.waterRepositoryProvider.get(), singletonCImpl.settingsRepositoryProvider.get(), singletonCImpl.notificationHelperProvider.get(), singletonCImpl.hydrationEngineProvider.get());
            }
          };

          case 11: // com.hydrationcompanion.data.repository.BottleRepository 
          return (T) new BottleRepository(singletonCImpl.bottleDao());

          case 12: // com.hydrationcompanion.service.PendingLogEvent 
          return (T) new PendingLogEvent();

          case 13: // com.hydrationcompanion.service.WorkerScheduler 
          return (T) new WorkerScheduler(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 14: // com.hydrationcompanion.service.ExportHelper 
          return (T) new ExportHelper(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.waterRepositoryProvider.get(), singletonCImpl.settingsRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
