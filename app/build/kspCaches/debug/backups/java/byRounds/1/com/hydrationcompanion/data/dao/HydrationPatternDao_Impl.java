package com.hydrationcompanion.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.hydrationcompanion.data.entity.HydrationPattern;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class HydrationPatternDao_Impl implements HydrationPatternDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<HydrationPattern> __insertionAdapterOfHydrationPattern;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public HydrationPatternDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfHydrationPattern = new EntityInsertionAdapter<HydrationPattern>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `hydration_patterns` (`id`,`hourOfDay`,`avgIntakeMl`,`drinkCount`,`reminderShownCount`,`reminderAcceptedCount`,`lastUpdated`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final HydrationPattern entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getHourOfDay());
        statement.bindDouble(3, entity.getAvgIntakeMl());
        statement.bindLong(4, entity.getDrinkCount());
        statement.bindLong(5, entity.getReminderShownCount());
        statement.bindLong(6, entity.getReminderAcceptedCount());
        statement.bindLong(7, entity.getLastUpdated());
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM hydration_patterns";
        return _query;
      }
    };
  }

  @Override
  public Object upsert(final HydrationPattern pattern,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfHydrationPattern.insert(pattern);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<HydrationPattern>> observeAll() {
    final String _sql = "SELECT * FROM hydration_patterns ORDER BY hourOfDay ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"hydration_patterns"}, new Callable<List<HydrationPattern>>() {
      @Override
      @NonNull
      public List<HydrationPattern> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfHourOfDay = CursorUtil.getColumnIndexOrThrow(_cursor, "hourOfDay");
          final int _cursorIndexOfAvgIntakeMl = CursorUtil.getColumnIndexOrThrow(_cursor, "avgIntakeMl");
          final int _cursorIndexOfDrinkCount = CursorUtil.getColumnIndexOrThrow(_cursor, "drinkCount");
          final int _cursorIndexOfReminderShownCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderShownCount");
          final int _cursorIndexOfReminderAcceptedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderAcceptedCount");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<HydrationPattern> _result = new ArrayList<HydrationPattern>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final HydrationPattern _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpHourOfDay;
            _tmpHourOfDay = _cursor.getInt(_cursorIndexOfHourOfDay);
            final float _tmpAvgIntakeMl;
            _tmpAvgIntakeMl = _cursor.getFloat(_cursorIndexOfAvgIntakeMl);
            final int _tmpDrinkCount;
            _tmpDrinkCount = _cursor.getInt(_cursorIndexOfDrinkCount);
            final int _tmpReminderShownCount;
            _tmpReminderShownCount = _cursor.getInt(_cursorIndexOfReminderShownCount);
            final int _tmpReminderAcceptedCount;
            _tmpReminderAcceptedCount = _cursor.getInt(_cursorIndexOfReminderAcceptedCount);
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _item = new HydrationPattern(_tmpId,_tmpHourOfDay,_tmpAvgIntakeMl,_tmpDrinkCount,_tmpReminderShownCount,_tmpReminderAcceptedCount,_tmpLastUpdated);
            _result.add(_item);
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
  public Object getAll(final Continuation<? super List<HydrationPattern>> $completion) {
    final String _sql = "SELECT * FROM hydration_patterns ORDER BY hourOfDay ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<HydrationPattern>>() {
      @Override
      @NonNull
      public List<HydrationPattern> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfHourOfDay = CursorUtil.getColumnIndexOrThrow(_cursor, "hourOfDay");
          final int _cursorIndexOfAvgIntakeMl = CursorUtil.getColumnIndexOrThrow(_cursor, "avgIntakeMl");
          final int _cursorIndexOfDrinkCount = CursorUtil.getColumnIndexOrThrow(_cursor, "drinkCount");
          final int _cursorIndexOfReminderShownCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderShownCount");
          final int _cursorIndexOfReminderAcceptedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderAcceptedCount");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<HydrationPattern> _result = new ArrayList<HydrationPattern>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final HydrationPattern _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpHourOfDay;
            _tmpHourOfDay = _cursor.getInt(_cursorIndexOfHourOfDay);
            final float _tmpAvgIntakeMl;
            _tmpAvgIntakeMl = _cursor.getFloat(_cursorIndexOfAvgIntakeMl);
            final int _tmpDrinkCount;
            _tmpDrinkCount = _cursor.getInt(_cursorIndexOfDrinkCount);
            final int _tmpReminderShownCount;
            _tmpReminderShownCount = _cursor.getInt(_cursorIndexOfReminderShownCount);
            final int _tmpReminderAcceptedCount;
            _tmpReminderAcceptedCount = _cursor.getInt(_cursorIndexOfReminderAcceptedCount);
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _item = new HydrationPattern(_tmpId,_tmpHourOfDay,_tmpAvgIntakeMl,_tmpDrinkCount,_tmpReminderShownCount,_tmpReminderAcceptedCount,_tmpLastUpdated);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getByHour(final int hour,
      final Continuation<? super HydrationPattern> $completion) {
    final String _sql = "SELECT * FROM hydration_patterns WHERE hourOfDay = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, hour);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<HydrationPattern>() {
      @Override
      @Nullable
      public HydrationPattern call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfHourOfDay = CursorUtil.getColumnIndexOrThrow(_cursor, "hourOfDay");
          final int _cursorIndexOfAvgIntakeMl = CursorUtil.getColumnIndexOrThrow(_cursor, "avgIntakeMl");
          final int _cursorIndexOfDrinkCount = CursorUtil.getColumnIndexOrThrow(_cursor, "drinkCount");
          final int _cursorIndexOfReminderShownCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderShownCount");
          final int _cursorIndexOfReminderAcceptedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderAcceptedCount");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final HydrationPattern _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpHourOfDay;
            _tmpHourOfDay = _cursor.getInt(_cursorIndexOfHourOfDay);
            final float _tmpAvgIntakeMl;
            _tmpAvgIntakeMl = _cursor.getFloat(_cursorIndexOfAvgIntakeMl);
            final int _tmpDrinkCount;
            _tmpDrinkCount = _cursor.getInt(_cursorIndexOfDrinkCount);
            final int _tmpReminderShownCount;
            _tmpReminderShownCount = _cursor.getInt(_cursorIndexOfReminderShownCount);
            final int _tmpReminderAcceptedCount;
            _tmpReminderAcceptedCount = _cursor.getInt(_cursorIndexOfReminderAcceptedCount);
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _result = new HydrationPattern(_tmpId,_tmpHourOfDay,_tmpAvgIntakeMl,_tmpDrinkCount,_tmpReminderShownCount,_tmpReminderAcceptedCount,_tmpLastUpdated);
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

  @Override
  public Object getTopByIntake(final int limit,
      final Continuation<? super List<HydrationPattern>> $completion) {
    final String _sql = "SELECT * FROM hydration_patterns ORDER BY avgIntakeMl DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<HydrationPattern>>() {
      @Override
      @NonNull
      public List<HydrationPattern> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfHourOfDay = CursorUtil.getColumnIndexOrThrow(_cursor, "hourOfDay");
          final int _cursorIndexOfAvgIntakeMl = CursorUtil.getColumnIndexOrThrow(_cursor, "avgIntakeMl");
          final int _cursorIndexOfDrinkCount = CursorUtil.getColumnIndexOrThrow(_cursor, "drinkCount");
          final int _cursorIndexOfReminderShownCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderShownCount");
          final int _cursorIndexOfReminderAcceptedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderAcceptedCount");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<HydrationPattern> _result = new ArrayList<HydrationPattern>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final HydrationPattern _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpHourOfDay;
            _tmpHourOfDay = _cursor.getInt(_cursorIndexOfHourOfDay);
            final float _tmpAvgIntakeMl;
            _tmpAvgIntakeMl = _cursor.getFloat(_cursorIndexOfAvgIntakeMl);
            final int _tmpDrinkCount;
            _tmpDrinkCount = _cursor.getInt(_cursorIndexOfDrinkCount);
            final int _tmpReminderShownCount;
            _tmpReminderShownCount = _cursor.getInt(_cursorIndexOfReminderShownCount);
            final int _tmpReminderAcceptedCount;
            _tmpReminderAcceptedCount = _cursor.getInt(_cursorIndexOfReminderAcceptedCount);
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _item = new HydrationPattern(_tmpId,_tmpHourOfDay,_tmpAvgIntakeMl,_tmpDrinkCount,_tmpReminderShownCount,_tmpReminderAcceptedCount,_tmpLastUpdated);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getConfirmedDrinkingHours(
      final Continuation<? super List<HydrationPattern>> $completion) {
    final String _sql = "SELECT * FROM hydration_patterns WHERE drinkCount >= 3 ORDER BY avgIntakeMl DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<HydrationPattern>>() {
      @Override
      @NonNull
      public List<HydrationPattern> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfHourOfDay = CursorUtil.getColumnIndexOrThrow(_cursor, "hourOfDay");
          final int _cursorIndexOfAvgIntakeMl = CursorUtil.getColumnIndexOrThrow(_cursor, "avgIntakeMl");
          final int _cursorIndexOfDrinkCount = CursorUtil.getColumnIndexOrThrow(_cursor, "drinkCount");
          final int _cursorIndexOfReminderShownCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderShownCount");
          final int _cursorIndexOfReminderAcceptedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderAcceptedCount");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<HydrationPattern> _result = new ArrayList<HydrationPattern>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final HydrationPattern _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpHourOfDay;
            _tmpHourOfDay = _cursor.getInt(_cursorIndexOfHourOfDay);
            final float _tmpAvgIntakeMl;
            _tmpAvgIntakeMl = _cursor.getFloat(_cursorIndexOfAvgIntakeMl);
            final int _tmpDrinkCount;
            _tmpDrinkCount = _cursor.getInt(_cursorIndexOfDrinkCount);
            final int _tmpReminderShownCount;
            _tmpReminderShownCount = _cursor.getInt(_cursorIndexOfReminderShownCount);
            final int _tmpReminderAcceptedCount;
            _tmpReminderAcceptedCount = _cursor.getInt(_cursorIndexOfReminderAcceptedCount);
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _item = new HydrationPattern(_tmpId,_tmpHourOfDay,_tmpAvgIntakeMl,_tmpDrinkCount,_tmpReminderShownCount,_tmpReminderAcceptedCount,_tmpLastUpdated);
            _result.add(_item);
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
