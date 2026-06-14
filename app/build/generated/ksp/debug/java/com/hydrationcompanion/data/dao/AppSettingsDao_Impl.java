package com.hydrationcompanion.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.hydrationcompanion.data.entity.AppSettings;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppSettingsDao_Impl implements AppSettingsDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<AppSettings> __insertionAdapterOfAppSettings;

  public AppSettingsDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAppSettings = new EntityInsertionAdapter<AppSettings>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `app_settings` (`id`,`dailyGoalMl`,`reminderThresholdMinutes`,`cooldownMinutes`,`ignoreCooldownMinutes`,`maxRemindersPerDay`,`defaultLogAmountMl`,`enabledTriggerApps`,`notificationSound`,`notificationVibration`,`quietHoursEnabled`,`quietHoursStart`,`quietHoursEnd`,`weekendRemindersEnabled`,`reminderFrequencyMinutes`,`activeBottleId`,`onboardingComplete`,`reminderScoreThreshold`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final AppSettings entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getDailyGoalMl());
        statement.bindLong(3, entity.getReminderThresholdMinutes());
        statement.bindLong(4, entity.getCooldownMinutes());
        statement.bindLong(5, entity.getIgnoreCooldownMinutes());
        statement.bindLong(6, entity.getMaxRemindersPerDay());
        statement.bindLong(7, entity.getDefaultLogAmountMl());
        statement.bindString(8, entity.getEnabledTriggerApps());
        final int _tmp = entity.getNotificationSound() ? 1 : 0;
        statement.bindLong(9, _tmp);
        final int _tmp_1 = entity.getNotificationVibration() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
        final int _tmp_2 = entity.getQuietHoursEnabled() ? 1 : 0;
        statement.bindLong(11, _tmp_2);
        statement.bindLong(12, entity.getQuietHoursStart());
        statement.bindLong(13, entity.getQuietHoursEnd());
        final int _tmp_3 = entity.getWeekendRemindersEnabled() ? 1 : 0;
        statement.bindLong(14, _tmp_3);
        statement.bindLong(15, entity.getReminderFrequencyMinutes());
        statement.bindLong(16, entity.getActiveBottleId());
        final int _tmp_4 = entity.getOnboardingComplete() ? 1 : 0;
        statement.bindLong(17, _tmp_4);
        statement.bindLong(18, entity.getReminderScoreThreshold());
      }
    };
  }

  @Override
  public Object upsert(final AppSettings settings, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfAppSettings.insert(settings);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<AppSettings> observe() {
    final String _sql = "SELECT * FROM app_settings WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"app_settings"}, new Callable<AppSettings>() {
      @Override
      @Nullable
      public AppSettings call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDailyGoalMl = CursorUtil.getColumnIndexOrThrow(_cursor, "dailyGoalMl");
          final int _cursorIndexOfReminderThresholdMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderThresholdMinutes");
          final int _cursorIndexOfCooldownMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "cooldownMinutes");
          final int _cursorIndexOfIgnoreCooldownMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "ignoreCooldownMinutes");
          final int _cursorIndexOfMaxRemindersPerDay = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRemindersPerDay");
          final int _cursorIndexOfDefaultLogAmountMl = CursorUtil.getColumnIndexOrThrow(_cursor, "defaultLogAmountMl");
          final int _cursorIndexOfEnabledTriggerApps = CursorUtil.getColumnIndexOrThrow(_cursor, "enabledTriggerApps");
          final int _cursorIndexOfNotificationSound = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationSound");
          final int _cursorIndexOfNotificationVibration = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationVibration");
          final int _cursorIndexOfQuietHoursEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "quietHoursEnabled");
          final int _cursorIndexOfQuietHoursStart = CursorUtil.getColumnIndexOrThrow(_cursor, "quietHoursStart");
          final int _cursorIndexOfQuietHoursEnd = CursorUtil.getColumnIndexOrThrow(_cursor, "quietHoursEnd");
          final int _cursorIndexOfWeekendRemindersEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "weekendRemindersEnabled");
          final int _cursorIndexOfReminderFrequencyMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderFrequencyMinutes");
          final int _cursorIndexOfActiveBottleId = CursorUtil.getColumnIndexOrThrow(_cursor, "activeBottleId");
          final int _cursorIndexOfOnboardingComplete = CursorUtil.getColumnIndexOrThrow(_cursor, "onboardingComplete");
          final int _cursorIndexOfReminderScoreThreshold = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderScoreThreshold");
          final AppSettings _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpDailyGoalMl;
            _tmpDailyGoalMl = _cursor.getInt(_cursorIndexOfDailyGoalMl);
            final int _tmpReminderThresholdMinutes;
            _tmpReminderThresholdMinutes = _cursor.getInt(_cursorIndexOfReminderThresholdMinutes);
            final int _tmpCooldownMinutes;
            _tmpCooldownMinutes = _cursor.getInt(_cursorIndexOfCooldownMinutes);
            final int _tmpIgnoreCooldownMinutes;
            _tmpIgnoreCooldownMinutes = _cursor.getInt(_cursorIndexOfIgnoreCooldownMinutes);
            final int _tmpMaxRemindersPerDay;
            _tmpMaxRemindersPerDay = _cursor.getInt(_cursorIndexOfMaxRemindersPerDay);
            final int _tmpDefaultLogAmountMl;
            _tmpDefaultLogAmountMl = _cursor.getInt(_cursorIndexOfDefaultLogAmountMl);
            final String _tmpEnabledTriggerApps;
            _tmpEnabledTriggerApps = _cursor.getString(_cursorIndexOfEnabledTriggerApps);
            final boolean _tmpNotificationSound;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNotificationSound);
            _tmpNotificationSound = _tmp != 0;
            final boolean _tmpNotificationVibration;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNotificationVibration);
            _tmpNotificationVibration = _tmp_1 != 0;
            final boolean _tmpQuietHoursEnabled;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfQuietHoursEnabled);
            _tmpQuietHoursEnabled = _tmp_2 != 0;
            final int _tmpQuietHoursStart;
            _tmpQuietHoursStart = _cursor.getInt(_cursorIndexOfQuietHoursStart);
            final int _tmpQuietHoursEnd;
            _tmpQuietHoursEnd = _cursor.getInt(_cursorIndexOfQuietHoursEnd);
            final boolean _tmpWeekendRemindersEnabled;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfWeekendRemindersEnabled);
            _tmpWeekendRemindersEnabled = _tmp_3 != 0;
            final int _tmpReminderFrequencyMinutes;
            _tmpReminderFrequencyMinutes = _cursor.getInt(_cursorIndexOfReminderFrequencyMinutes);
            final long _tmpActiveBottleId;
            _tmpActiveBottleId = _cursor.getLong(_cursorIndexOfActiveBottleId);
            final boolean _tmpOnboardingComplete;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfOnboardingComplete);
            _tmpOnboardingComplete = _tmp_4 != 0;
            final int _tmpReminderScoreThreshold;
            _tmpReminderScoreThreshold = _cursor.getInt(_cursorIndexOfReminderScoreThreshold);
            _result = new AppSettings(_tmpId,_tmpDailyGoalMl,_tmpReminderThresholdMinutes,_tmpCooldownMinutes,_tmpIgnoreCooldownMinutes,_tmpMaxRemindersPerDay,_tmpDefaultLogAmountMl,_tmpEnabledTriggerApps,_tmpNotificationSound,_tmpNotificationVibration,_tmpQuietHoursEnabled,_tmpQuietHoursStart,_tmpQuietHoursEnd,_tmpWeekendRemindersEnabled,_tmpReminderFrequencyMinutes,_tmpActiveBottleId,_tmpOnboardingComplete,_tmpReminderScoreThreshold);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object get(final Continuation<? super AppSettings> $completion) {
    final String _sql = "SELECT * FROM app_settings WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<AppSettings>() {
      @Override
      @Nullable
      public AppSettings call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDailyGoalMl = CursorUtil.getColumnIndexOrThrow(_cursor, "dailyGoalMl");
          final int _cursorIndexOfReminderThresholdMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderThresholdMinutes");
          final int _cursorIndexOfCooldownMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "cooldownMinutes");
          final int _cursorIndexOfIgnoreCooldownMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "ignoreCooldownMinutes");
          final int _cursorIndexOfMaxRemindersPerDay = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRemindersPerDay");
          final int _cursorIndexOfDefaultLogAmountMl = CursorUtil.getColumnIndexOrThrow(_cursor, "defaultLogAmountMl");
          final int _cursorIndexOfEnabledTriggerApps = CursorUtil.getColumnIndexOrThrow(_cursor, "enabledTriggerApps");
          final int _cursorIndexOfNotificationSound = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationSound");
          final int _cursorIndexOfNotificationVibration = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationVibration");
          final int _cursorIndexOfQuietHoursEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "quietHoursEnabled");
          final int _cursorIndexOfQuietHoursStart = CursorUtil.getColumnIndexOrThrow(_cursor, "quietHoursStart");
          final int _cursorIndexOfQuietHoursEnd = CursorUtil.getColumnIndexOrThrow(_cursor, "quietHoursEnd");
          final int _cursorIndexOfWeekendRemindersEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "weekendRemindersEnabled");
          final int _cursorIndexOfReminderFrequencyMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderFrequencyMinutes");
          final int _cursorIndexOfActiveBottleId = CursorUtil.getColumnIndexOrThrow(_cursor, "activeBottleId");
          final int _cursorIndexOfOnboardingComplete = CursorUtil.getColumnIndexOrThrow(_cursor, "onboardingComplete");
          final int _cursorIndexOfReminderScoreThreshold = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderScoreThreshold");
          final AppSettings _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpDailyGoalMl;
            _tmpDailyGoalMl = _cursor.getInt(_cursorIndexOfDailyGoalMl);
            final int _tmpReminderThresholdMinutes;
            _tmpReminderThresholdMinutes = _cursor.getInt(_cursorIndexOfReminderThresholdMinutes);
            final int _tmpCooldownMinutes;
            _tmpCooldownMinutes = _cursor.getInt(_cursorIndexOfCooldownMinutes);
            final int _tmpIgnoreCooldownMinutes;
            _tmpIgnoreCooldownMinutes = _cursor.getInt(_cursorIndexOfIgnoreCooldownMinutes);
            final int _tmpMaxRemindersPerDay;
            _tmpMaxRemindersPerDay = _cursor.getInt(_cursorIndexOfMaxRemindersPerDay);
            final int _tmpDefaultLogAmountMl;
            _tmpDefaultLogAmountMl = _cursor.getInt(_cursorIndexOfDefaultLogAmountMl);
            final String _tmpEnabledTriggerApps;
            _tmpEnabledTriggerApps = _cursor.getString(_cursorIndexOfEnabledTriggerApps);
            final boolean _tmpNotificationSound;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNotificationSound);
            _tmpNotificationSound = _tmp != 0;
            final boolean _tmpNotificationVibration;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNotificationVibration);
            _tmpNotificationVibration = _tmp_1 != 0;
            final boolean _tmpQuietHoursEnabled;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfQuietHoursEnabled);
            _tmpQuietHoursEnabled = _tmp_2 != 0;
            final int _tmpQuietHoursStart;
            _tmpQuietHoursStart = _cursor.getInt(_cursorIndexOfQuietHoursStart);
            final int _tmpQuietHoursEnd;
            _tmpQuietHoursEnd = _cursor.getInt(_cursorIndexOfQuietHoursEnd);
            final boolean _tmpWeekendRemindersEnabled;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfWeekendRemindersEnabled);
            _tmpWeekendRemindersEnabled = _tmp_3 != 0;
            final int _tmpReminderFrequencyMinutes;
            _tmpReminderFrequencyMinutes = _cursor.getInt(_cursorIndexOfReminderFrequencyMinutes);
            final long _tmpActiveBottleId;
            _tmpActiveBottleId = _cursor.getLong(_cursorIndexOfActiveBottleId);
            final boolean _tmpOnboardingComplete;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfOnboardingComplete);
            _tmpOnboardingComplete = _tmp_4 != 0;
            final int _tmpReminderScoreThreshold;
            _tmpReminderScoreThreshold = _cursor.getInt(_cursorIndexOfReminderScoreThreshold);
            _result = new AppSettings(_tmpId,_tmpDailyGoalMl,_tmpReminderThresholdMinutes,_tmpCooldownMinutes,_tmpIgnoreCooldownMinutes,_tmpMaxRemindersPerDay,_tmpDefaultLogAmountMl,_tmpEnabledTriggerApps,_tmpNotificationSound,_tmpNotificationVibration,_tmpQuietHoursEnabled,_tmpQuietHoursStart,_tmpQuietHoursEnd,_tmpWeekendRemindersEnabled,_tmpReminderFrequencyMinutes,_tmpActiveBottleId,_tmpOnboardingComplete,_tmpReminderScoreThreshold);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
