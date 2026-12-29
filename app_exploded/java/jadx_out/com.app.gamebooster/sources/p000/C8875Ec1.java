package p000;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Ec1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C8875Ec1 extends SQLiteOpenHelper {

    /* renamed from: b */
    public static final Object f3527b;

    /* renamed from: c */
    public static final String[] f3528c;

    /* renamed from: a */
    public final C12938rh1 f3529a;

    /* renamed from: Ec1$a */
    public static final class C0303a {
        public /* synthetic */ C0303a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0303a() {
        }
    }

    static {
        new C0303a(null);
        f3527b = new Object();
        f3528c = new String[]{"CREATE INDEX notification_notification_id_idx ON notification(notification_id); ", "CREATE INDEX notification_android_notification_id_idx ON notification(android_notification_id); ", "CREATE INDEX notification_group_id_idx ON notification(group_id); ", "CREATE INDEX notification_collapse_id_idx ON notification(collapse_id); ", "CREATE INDEX notification_created_time_idx ON notification(created_time); ", "CREATE INDEX notification_expire_time_idx ON notification(expire_time); "};
    }

    public /* synthetic */ C8875Ec1(C12938rh1 c12938rh1, Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(c12938rh1, context, (i2 & 4) != 0 ? 9 : i);
    }

    /* renamed from: A */
    public static void m1922A(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: C */
    public final int m1923C(String str, ContentValues contentValues, String str2, String[] strArr) {
        String str3;
        String str4;
        AbstractC10379bz0.m10865q(contentValues, AdaptyCustomAssetTypeAdapterFactory.VALUES);
        String contentValues2 = contentValues.toString();
        AbstractC10379bz0.m10864p(contentValues2, "toString(...)");
        int i = 0;
        if (contentValues2.length() == 0) {
            return 0;
        }
        synchronized (f3527b) {
            SQLiteDatabase m1927g = m1927g();
            try {
                try {
                    try {
                        m1927g.beginTransaction();
                        i = m1927g.update(str, contentValues, str2, strArr);
                        m1927g.setTransactionSuccessful();
                    } finally {
                    }
                } catch (IllegalStateException e) {
                    PS0.m5635b("Error under update transaction under table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e);
                    try {
                        m1927g.endTransaction();
                    } catch (SQLiteException e2) {
                        e = e2;
                        str4 = "Error closing transaction! ";
                        PS0.m5635b(str4, e);
                        return i;
                    } catch (IllegalStateException e3) {
                        e = e3;
                        str3 = "Error closing transaction! ";
                        PS0.m5635b(str3, e);
                        return i;
                    }
                }
            } catch (SQLiteException e4) {
                PS0.m5635b("Error updating on table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e4);
                try {
                    m1927g.endTransaction();
                } catch (SQLiteException e5) {
                    e = e5;
                    str4 = "Error closing transaction! ";
                    PS0.m5635b(str4, e);
                    return i;
                } catch (IllegalStateException e6) {
                    e = e6;
                    str3 = "Error closing transaction! ";
                    PS0.m5635b(str3, e);
                    return i;
                }
            }
            try {
                m1927g.endTransaction();
            } catch (SQLiteException e7) {
                e = e7;
                str4 = "Error closing transaction! ";
                PS0.m5635b(str4, e);
                return i;
            } catch (IllegalStateException e8) {
                e = e8;
                str3 = "Error closing transaction! ";
                PS0.m5635b(str3, e);
                return i;
            }
        }
        return i;
    }

    /* renamed from: D */
    public final void m1924D(SQLiteDatabase sQLiteDatabase) {
        this.f3529a.getClass();
        try {
            sQLiteDatabase.execSQL("BEGIN TRANSACTION;");
            sQLiteDatabase.execSQL("CREATE TEMPORARY TABLE outcome_backup(_id,session,notification_ids,name,timestamp);");
            sQLiteDatabase.execSQL("INSERT INTO outcome_backup SELECT _id,session,notification_ids,name,timestamp FROM outcome;");
            sQLiteDatabase.execSQL("DROP TABLE outcome;");
            sQLiteDatabase.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,session TEXT,notification_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT);");
            sQLiteDatabase.execSQL("INSERT INTO outcome (_id,session,notification_ids,name,timestamp, weight) SELECT _id,session,notification_ids,name,timestamp, 0 FROM outcome_backup;");
            sQLiteDatabase.execSQL("DROP TABLE outcome_backup;");
        } catch (SQLiteException e) {
            e.printStackTrace();
        } finally {
            sQLiteDatabase.execSQL("COMMIT;");
        }
    }

    /* renamed from: c */
    public final void m1925c(String str, String[] strArr, String str2) {
        String str3;
        String str4;
        synchronized (f3527b) {
            SQLiteDatabase m1927g = m1927g();
            try {
                try {
                    try {
                        m1927g.beginTransaction();
                        m1927g.delete(str, str2, strArr);
                        m1927g.setTransactionSuccessful();
                    } catch (SQLiteException e) {
                        PS0.m5635b("Error deleting on table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e);
                        try {
                            m1927g.endTransaction();
                        } catch (SQLiteException e2) {
                            e = e2;
                            str4 = "Error closing transaction! ";
                            PS0.m5635b(str4, e);
                        } catch (IllegalStateException e3) {
                            e = e3;
                            str3 = "Error closing transaction! ";
                            PS0.m5635b(str3, e);
                        }
                    }
                } catch (IllegalStateException e4) {
                    PS0.m5635b("Error under delete transaction under table: " + str + " with whereClause: " + str2 + " and whereArgs: " + strArr, e4);
                    try {
                        m1927g.endTransaction();
                    } catch (SQLiteException e5) {
                        e = e5;
                        str4 = "Error closing transaction! ";
                        PS0.m5635b(str4, e);
                    } catch (IllegalStateException e6) {
                        e = e6;
                        str3 = "Error closing transaction! ";
                        PS0.m5635b(str3, e);
                    }
                }
                try {
                    m1927g.endTransaction();
                } catch (SQLiteException e7) {
                    e = e7;
                    str4 = "Error closing transaction! ";
                    PS0.m5635b(str4, e);
                } catch (IllegalStateException e8) {
                    e = e8;
                    str3 = "Error closing transaction! ";
                    PS0.m5635b(str3, e);
                }
            } finally {
            }
        }
    }

    /* renamed from: e */
    public final SQLiteDatabase m1926e() {
        SQLiteDatabase writableDatabase;
        synchronized (f3527b) {
            try {
                writableDatabase = getWritableDatabase();
                AbstractC10379bz0.m10862n(writableDatabase);
            } catch (SQLiteCantOpenDatabaseException e) {
                throw e;
            } catch (SQLiteDatabaseLockedException e2) {
                throw e2;
            }
        }
        return writableDatabase;
    }

    /* renamed from: g */
    public final SQLiteDatabase m1927g() {
        SQLiteDatabase m1926e;
        synchronized (f3527b) {
            int i = 0;
            while (true) {
                try {
                    m1926e = m1926e();
                } catch (SQLiteCantOpenDatabaseException e) {
                    i++;
                    if (i >= 5) {
                        throw e;
                    }
                    SystemClock.sleep(i * 400);
                } catch (SQLiteDatabaseLockedException e2) {
                    i++;
                    if (i >= 5) {
                        throw e2;
                    }
                    SystemClock.sleep(i * 400);
                }
            }
        }
        return m1926e;
    }

    /* renamed from: h */
    public final void m1928h(String str, ContentValues contentValues) {
        String str2;
        String str3;
        synchronized (f3527b) {
            SQLiteDatabase m1927g = m1927g();
            try {
                try {
                    m1927g.beginTransaction();
                    m1927g.insert(str, null, contentValues);
                    m1927g.setTransactionSuccessful();
                } catch (SQLiteException e) {
                    PS0.m5635b("Error inserting on table: " + str + " with nullColumnHack: null and values: " + contentValues, e);
                    try {
                        m1927g.endTransaction();
                    } catch (SQLiteException e2) {
                        e = e2;
                        str3 = "Error closing transaction! ";
                        PS0.m5635b(str3, e);
                    } catch (IllegalStateException e3) {
                        e = e3;
                        str2 = "Error closing transaction! ";
                        PS0.m5635b(str2, e);
                    }
                } catch (IllegalStateException e4) {
                    PS0.m5635b("Error under inserting transaction under table: " + str + " with nullColumnHack: null and values: " + contentValues, e4);
                    try {
                        m1927g.endTransaction();
                    } catch (SQLiteException e5) {
                        e = e5;
                        str3 = "Error closing transaction! ";
                        PS0.m5635b(str3, e);
                    } catch (IllegalStateException e6) {
                        e = e6;
                        str2 = "Error closing transaction! ";
                        PS0.m5635b(str2, e);
                    }
                }
                try {
                    m1927g.endTransaction();
                } catch (SQLiteException e7) {
                    e = e7;
                    str3 = "Error closing transaction! ";
                    PS0.m5635b(str3, e);
                } catch (IllegalStateException e8) {
                    e = e8;
                    str2 = "Error closing transaction! ";
                    PS0.m5635b(str2, e);
                }
            } finally {
            }
        }
    }

    /* renamed from: i */
    public final void m1929i(ContentValues contentValues) {
        String str;
        String str2;
        synchronized (f3527b) {
            SQLiteDatabase m1927g = m1927g();
            try {
                try {
                    m1927g.beginTransaction();
                    m1927g.insertOrThrow("notification", null, contentValues);
                    m1927g.setTransactionSuccessful();
                    try {
                        m1927g.endTransaction();
                    } catch (SQLiteException e) {
                        e = e;
                        str2 = "Error closing transaction! ";
                        PS0.m5635b(str2, e);
                    } catch (IllegalStateException e2) {
                        e = e2;
                        str = "Error closing transaction! ";
                        PS0.m5635b(str, e);
                    }
                } finally {
                }
            } catch (SQLiteException e3) {
                PS0.m5635b("Error inserting or throw on table: notification with nullColumnHack: null and values: " + contentValues, e3);
                try {
                    m1927g.endTransaction();
                } catch (SQLiteException e4) {
                    e = e4;
                    str2 = "Error closing transaction! ";
                    PS0.m5635b(str2, e);
                } catch (IllegalStateException e5) {
                    e = e5;
                    str = "Error closing transaction! ";
                    PS0.m5635b(str, e);
                }
            } catch (IllegalStateException e6) {
                PS0.m5635b("Error under inserting or throw transaction under table: notification with nullColumnHack: null and values: " + contentValues, e6);
                try {
                    m1927g.endTransaction();
                } catch (SQLiteException e7) {
                    e = e7;
                    str2 = "Error closing transaction! ";
                    PS0.m5635b(str2, e);
                } catch (IllegalStateException e8) {
                    e = e8;
                    str = "Error closing transaction! ";
                    PS0.m5635b(str, e);
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        AbstractC10379bz0.m10865q(sQLiteDatabase, "db");
        sQLiteDatabase.execSQL("CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);");
        sQLiteDatabase.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT,session_time INTEGER);");
        sQLiteDatabase.execSQL("CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);");
        sQLiteDatabase.execSQL("CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
        for (String str : f3528c) {
            sQLiteDatabase.execSQL(str);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        AbstractC10379bz0.m10865q(sQLiteDatabase, "db");
        PS0.m5640g("SDK version rolled back! Clearing OneSignal.db as it could be in an unexpected state.", null);
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
        try {
            ArrayList arrayList = new ArrayList(rawQuery.getCount());
            while (rawQuery.moveToNext()) {
                String string = rawQuery.getString(0);
                AbstractC10379bz0.m10864p(string, "getString(...)");
                arrayList.add(string);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!E12.m1735v0(str, "sqlite_", false)) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                }
            }
            rawQuery.close();
            onCreate(sQLiteDatabase);
        } finally {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        AbstractC10379bz0.m10865q(sQLiteDatabase, "db");
        PS0.m5634a("OneSignal Database onUpgrade from: " + i + " to: " + i2, null);
        try {
            m1930p(sQLiteDatabase, i, i2);
        } catch (SQLiteException e) {
            PS0.m5635b("Error in upgrade, migration may have already run! Skipping!", e);
        }
    }

    /* renamed from: p */
    public final synchronized void m1930p(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 2 && i2 >= 2) {
            try {
                m1922A(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN collapse_id TEXT;");
                m1922A(sQLiteDatabase, "CREATE INDEX notification_group_id_idx ON notification(group_id); ");
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i < 3 && i2 >= 3) {
            m1922A(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN expire_time TIMESTAMP;");
            m1922A(sQLiteDatabase, "UPDATE notification SET expire_time = created_time + 259200;");
            m1922A(sQLiteDatabase, "CREATE INDEX notification_expire_time_idx ON notification(expire_time); ");
        }
        if (i < 4 && i2 >= 4) {
            m1922A(sQLiteDatabase, "CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_ids TEXT,name TEXT,session TEXT,params TEXT,timestamp TIMESTAMP);");
        }
        if (i < 5 && i2 >= 5) {
            m1922A(sQLiteDatabase, "CREATE TABLE cached_unique_outcome_notification (_id INTEGER PRIMARY KEY,notification_id TEXT,name TEXT);");
            m1924D(sQLiteDatabase);
        }
        if (i == 5 && i2 >= 6) {
            m1924D(sQLiteDatabase);
        }
        if (i < 7 && i2 >= 7) {
            m1922A(sQLiteDatabase, "CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);");
        }
        if (i < 8 && i2 >= 8) {
            synchronized (this) {
                this.f3529a.getClass();
                C12938rh1.m33935b(sQLiteDatabase);
                this.f3529a.getClass();
                C12938rh1.m33934a(sQLiteDatabase);
            }
        }
        if (i < 9 && i2 >= 9) {
            this.f3529a.getClass();
            try {
                try {
                    sQLiteDatabase.execSQL("BEGIN TRANSACTION;");
                    sQLiteDatabase.execSQL("ALTER TABLE outcome ADD COLUMN session_time INTEGER DEFAULT 1;");
                } catch (SQLiteException e) {
                    e.printStackTrace();
                }
            } finally {
                sQLiteDatabase.execSQL("COMMIT;");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8875Ec1(C12938rh1 c12938rh1, Context context, int i) {
        super(context, "OneSignal.db", (SQLiteDatabase.CursorFactory) null, i);
        AbstractC10379bz0.m10865q(c12938rh1, "_outcomeTableProvider");
        this.f3529a = c12938rh1;
    }
}
