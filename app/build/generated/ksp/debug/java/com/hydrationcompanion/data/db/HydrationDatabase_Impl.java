package com.hydrationcompanion.data.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.hydrationcompanion.data.dao.AppSettingsDao;
import com.hydrationcompanion.data.dao.AppSettingsDao_Impl;
import com.hydrationcompanion.data.dao.BottleDao;
import com.hydrationcompanion.data.dao.BottleDao_Impl;
import com.hydrationcompanion.data.dao.HydrationPatternDao;
import com.hydrationcompanion.data.dao.HydrationPatternDao_Impl;
import com.hydrationcompanion.data.dao.ReminderHistoryDao;
import com.hydrationcompanion.data.dao.ReminderHistoryDao_Impl;
import com.hydrationcompanion.data.dao.WaterEntryDao;
import com.hydrationcompanion.data.dao.WaterEntryDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class HydrationDatabase_Impl extends HydrationDatabase {
  private volatile WaterEntryDao _waterEntryDao;

  private volatile AppSettingsDao _appSettingsDao;

  private volatile ReminderHistoryDao _reminderHistoryDao;

  private volatile BottleDao _bottleDao;

  private volatile HydrationPatternDao _hydrationPatternDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `water_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `amountMl` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `app_settings` (`id` INTEGER NOT NULL, `dailyGoalMl` INTEGER NOT NULL, `reminderThresholdMinutes` INTEGER NOT NULL, `cooldownMinutes` INTEGER NOT NULL, `ignoreCooldownMinutes` INTEGER NOT NULL, `maxRemindersPerDay` INTEGER NOT NULL, `defaultLogAmountMl` INTEGER NOT NULL, `enabledTriggerApps` TEXT NOT NULL, `notificationSound` INTEGER NOT NULL, `notificationVibration` INTEGER NOT NULL, `quietHoursEnabled` INTEGER NOT NULL, `quietHoursStart` INTEGER NOT NULL, `quietHoursEnd` INTEGER NOT NULL, `weekendRemindersEnabled` INTEGER NOT NULL, `reminderFrequencyMinutes` INTEGER NOT NULL, `activeBottleId` INTEGER NOT NULL, `onboardingComplete` INTEGER NOT NULL, `reminderScoreThreshold` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `reminder_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `actionTaken` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `bottles` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `volumeMl` INTEGER NOT NULL, `emoji` TEXT NOT NULL, `isPreset` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `hydration_patterns` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `hourOfDay` INTEGER NOT NULL, `avgIntakeMl` REAL NOT NULL, `drinkCount` INTEGER NOT NULL, `reminderShownCount` INTEGER NOT NULL, `reminderAcceptedCount` INTEGER NOT NULL, `lastUpdated` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_hydration_patterns_hourOfDay` ON `hydration_patterns` (`hourOfDay`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c500b40f62e822da29ad1292dd678cff')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `water_entries`");
        db.execSQL("DROP TABLE IF EXISTS `app_settings`");
        db.execSQL("DROP TABLE IF EXISTS `reminder_history`");
        db.execSQL("DROP TABLE IF EXISTS `bottles`");
        db.execSQL("DROP TABLE IF EXISTS `hydration_patterns`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsWaterEntries = new HashMap<String, TableInfo.Column>(3);
        _columnsWaterEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWaterEntries.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWaterEntries.put("amountMl", new TableInfo.Column("amountMl", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWaterEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWaterEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWaterEntries = new TableInfo("water_entries", _columnsWaterEntries, _foreignKeysWaterEntries, _indicesWaterEntries);
        final TableInfo _existingWaterEntries = TableInfo.read(db, "water_entries");
        if (!_infoWaterEntries.equals(_existingWaterEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "water_entries(com.hydrationcompanion.data.entity.WaterEntry).\n"
                  + " Expected:\n" + _infoWaterEntries + "\n"
                  + " Found:\n" + _existingWaterEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsAppSettings = new HashMap<String, TableInfo.Column>(18);
        _columnsAppSettings.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("dailyGoalMl", new TableInfo.Column("dailyGoalMl", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("reminderThresholdMinutes", new TableInfo.Column("reminderThresholdMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("cooldownMinutes", new TableInfo.Column("cooldownMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("ignoreCooldownMinutes", new TableInfo.Column("ignoreCooldownMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("maxRemindersPerDay", new TableInfo.Column("maxRemindersPerDay", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("defaultLogAmountMl", new TableInfo.Column("defaultLogAmountMl", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("enabledTriggerApps", new TableInfo.Column("enabledTriggerApps", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("notificationSound", new TableInfo.Column("notificationSound", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("notificationVibration", new TableInfo.Column("notificationVibration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("quietHoursEnabled", new TableInfo.Column("quietHoursEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("quietHoursStart", new TableInfo.Column("quietHoursStart", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("quietHoursEnd", new TableInfo.Column("quietHoursEnd", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("weekendRemindersEnabled", new TableInfo.Column("weekendRemindersEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("reminderFrequencyMinutes", new TableInfo.Column("reminderFrequencyMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("activeBottleId", new TableInfo.Column("activeBottleId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("onboardingComplete", new TableInfo.Column("onboardingComplete", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("reminderScoreThreshold", new TableInfo.Column("reminderScoreThreshold", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAppSettings = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAppSettings = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAppSettings = new TableInfo("app_settings", _columnsAppSettings, _foreignKeysAppSettings, _indicesAppSettings);
        final TableInfo _existingAppSettings = TableInfo.read(db, "app_settings");
        if (!_infoAppSettings.equals(_existingAppSettings)) {
          return new RoomOpenHelper.ValidationResult(false, "app_settings(com.hydrationcompanion.data.entity.AppSettings).\n"
                  + " Expected:\n" + _infoAppSettings + "\n"
                  + " Found:\n" + _existingAppSettings);
        }
        final HashMap<String, TableInfo.Column> _columnsReminderHistory = new HashMap<String, TableInfo.Column>(3);
        _columnsReminderHistory.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminderHistory.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminderHistory.put("actionTaken", new TableInfo.Column("actionTaken", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysReminderHistory = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesReminderHistory = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoReminderHistory = new TableInfo("reminder_history", _columnsReminderHistory, _foreignKeysReminderHistory, _indicesReminderHistory);
        final TableInfo _existingReminderHistory = TableInfo.read(db, "reminder_history");
        if (!_infoReminderHistory.equals(_existingReminderHistory)) {
          return new RoomOpenHelper.ValidationResult(false, "reminder_history(com.hydrationcompanion.data.entity.ReminderHistory).\n"
                  + " Expected:\n" + _infoReminderHistory + "\n"
                  + " Found:\n" + _existingReminderHistory);
        }
        final HashMap<String, TableInfo.Column> _columnsBottles = new HashMap<String, TableInfo.Column>(5);
        _columnsBottles.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBottles.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBottles.put("volumeMl", new TableInfo.Column("volumeMl", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBottles.put("emoji", new TableInfo.Column("emoji", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBottles.put("isPreset", new TableInfo.Column("isPreset", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBottles = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBottles = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBottles = new TableInfo("bottles", _columnsBottles, _foreignKeysBottles, _indicesBottles);
        final TableInfo _existingBottles = TableInfo.read(db, "bottles");
        if (!_infoBottles.equals(_existingBottles)) {
          return new RoomOpenHelper.ValidationResult(false, "bottles(com.hydrationcompanion.data.entity.Bottle).\n"
                  + " Expected:\n" + _infoBottles + "\n"
                  + " Found:\n" + _existingBottles);
        }
        final HashMap<String, TableInfo.Column> _columnsHydrationPatterns = new HashMap<String, TableInfo.Column>(7);
        _columnsHydrationPatterns.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHydrationPatterns.put("hourOfDay", new TableInfo.Column("hourOfDay", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHydrationPatterns.put("avgIntakeMl", new TableInfo.Column("avgIntakeMl", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHydrationPatterns.put("drinkCount", new TableInfo.Column("drinkCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHydrationPatterns.put("reminderShownCount", new TableInfo.Column("reminderShownCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHydrationPatterns.put("reminderAcceptedCount", new TableInfo.Column("reminderAcceptedCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHydrationPatterns.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysHydrationPatterns = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesHydrationPatterns = new HashSet<TableInfo.Index>(1);
        _indicesHydrationPatterns.add(new TableInfo.Index("index_hydration_patterns_hourOfDay", true, Arrays.asList("hourOfDay"), Arrays.asList("ASC")));
        final TableInfo _infoHydrationPatterns = new TableInfo("hydration_patterns", _columnsHydrationPatterns, _foreignKeysHydrationPatterns, _indicesHydrationPatterns);
        final TableInfo _existingHydrationPatterns = TableInfo.read(db, "hydration_patterns");
        if (!_infoHydrationPatterns.equals(_existingHydrationPatterns)) {
          return new RoomOpenHelper.ValidationResult(false, "hydration_patterns(com.hydrationcompanion.data.entity.HydrationPattern).\n"
                  + " Expected:\n" + _infoHydrationPatterns + "\n"
                  + " Found:\n" + _existingHydrationPatterns);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "c500b40f62e822da29ad1292dd678cff", "5cda8d7070c5876b53af2d31ba665697");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "water_entries","app_settings","reminder_history","bottles","hydration_patterns");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `water_entries`");
      _db.execSQL("DELETE FROM `app_settings`");
      _db.execSQL("DELETE FROM `reminder_history`");
      _db.execSQL("DELETE FROM `bottles`");
      _db.execSQL("DELETE FROM `hydration_patterns`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(WaterEntryDao.class, WaterEntryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AppSettingsDao.class, AppSettingsDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ReminderHistoryDao.class, ReminderHistoryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BottleDao.class, BottleDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(HydrationPatternDao.class, HydrationPatternDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public WaterEntryDao waterEntryDao() {
    if (_waterEntryDao != null) {
      return _waterEntryDao;
    } else {
      synchronized(this) {
        if(_waterEntryDao == null) {
          _waterEntryDao = new WaterEntryDao_Impl(this);
        }
        return _waterEntryDao;
      }
    }
  }

  @Override
  public AppSettingsDao appSettingsDao() {
    if (_appSettingsDao != null) {
      return _appSettingsDao;
    } else {
      synchronized(this) {
        if(_appSettingsDao == null) {
          _appSettingsDao = new AppSettingsDao_Impl(this);
        }
        return _appSettingsDao;
      }
    }
  }

  @Override
  public ReminderHistoryDao reminderHistoryDao() {
    if (_reminderHistoryDao != null) {
      return _reminderHistoryDao;
    } else {
      synchronized(this) {
        if(_reminderHistoryDao == null) {
          _reminderHistoryDao = new ReminderHistoryDao_Impl(this);
        }
        return _reminderHistoryDao;
      }
    }
  }

  @Override
  public BottleDao bottleDao() {
    if (_bottleDao != null) {
      return _bottleDao;
    } else {
      synchronized(this) {
        if(_bottleDao == null) {
          _bottleDao = new BottleDao_Impl(this);
        }
        return _bottleDao;
      }
    }
  }

  @Override
  public HydrationPatternDao hydrationPatternDao() {
    if (_hydrationPatternDao != null) {
      return _hydrationPatternDao;
    } else {
      synchronized(this) {
        if(_hydrationPatternDao == null) {
          _hydrationPatternDao = new HydrationPatternDao_Impl(this);
        }
        return _hydrationPatternDao;
      }
    }
  }
}
