package com.hydrationcompanion.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.hydrationcompanion.data.entity.Bottle;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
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
public final class BottleDao_Impl implements BottleDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Bottle> __insertionAdapterOfBottle;

  private final EntityDeletionOrUpdateAdapter<Bottle> __deletionAdapterOfBottle;

  private final EntityDeletionOrUpdateAdapter<Bottle> __updateAdapterOfBottle;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllCustom;

  public BottleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBottle = new EntityInsertionAdapter<Bottle>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `bottles` (`id`,`name`,`volumeMl`,`emoji`,`isPreset`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Bottle entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindLong(3, entity.getVolumeMl());
        statement.bindString(4, entity.getEmoji());
        final int _tmp = entity.isPreset() ? 1 : 0;
        statement.bindLong(5, _tmp);
      }
    };
    this.__deletionAdapterOfBottle = new EntityDeletionOrUpdateAdapter<Bottle>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `bottles` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Bottle entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfBottle = new EntityDeletionOrUpdateAdapter<Bottle>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `bottles` SET `id` = ?,`name` = ?,`volumeMl` = ?,`emoji` = ?,`isPreset` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Bottle entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindLong(3, entity.getVolumeMl());
        statement.bindString(4, entity.getEmoji());
        final int _tmp = entity.isPreset() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindLong(6, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteAllCustom = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM bottles WHERE isPreset = 0";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final Bottle bottle, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfBottle.insertAndReturnId(bottle);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Bottle bottle, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfBottle.handle(bottle);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Bottle bottle, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfBottle.handle(bottle);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAllCustom(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllCustom.acquire();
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
          __preparedStmtOfDeleteAllCustom.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Bottle>> observeAll() {
    final String _sql = "SELECT * FROM bottles ORDER BY volumeMl ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"bottles"}, new Callable<List<Bottle>>() {
      @Override
      @NonNull
      public List<Bottle> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfVolumeMl = CursorUtil.getColumnIndexOrThrow(_cursor, "volumeMl");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfIsPreset = CursorUtil.getColumnIndexOrThrow(_cursor, "isPreset");
          final List<Bottle> _result = new ArrayList<Bottle>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Bottle _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final int _tmpVolumeMl;
            _tmpVolumeMl = _cursor.getInt(_cursorIndexOfVolumeMl);
            final String _tmpEmoji;
            _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            final boolean _tmpIsPreset;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPreset);
            _tmpIsPreset = _tmp != 0;
            _item = new Bottle(_tmpId,_tmpName,_tmpVolumeMl,_tmpEmoji,_tmpIsPreset);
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
  public Object getAll(final Continuation<? super List<Bottle>> $completion) {
    final String _sql = "SELECT * FROM bottles ORDER BY volumeMl ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Bottle>>() {
      @Override
      @NonNull
      public List<Bottle> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfVolumeMl = CursorUtil.getColumnIndexOrThrow(_cursor, "volumeMl");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfIsPreset = CursorUtil.getColumnIndexOrThrow(_cursor, "isPreset");
          final List<Bottle> _result = new ArrayList<Bottle>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Bottle _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final int _tmpVolumeMl;
            _tmpVolumeMl = _cursor.getInt(_cursorIndexOfVolumeMl);
            final String _tmpEmoji;
            _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            final boolean _tmpIsPreset;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPreset);
            _tmpIsPreset = _tmp != 0;
            _item = new Bottle(_tmpId,_tmpName,_tmpVolumeMl,_tmpEmoji,_tmpIsPreset);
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
  public Object countPresets(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM bottles WHERE isPreset = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
