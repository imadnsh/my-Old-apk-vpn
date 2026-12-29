package com.ironsource;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.T4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3632T4 extends SQLiteOpenHelper {

    /* renamed from: a */
    private static C3614S4 f29876a = new C3614S4();

    public C3632T4(Context context) {
        super(context, "reports", (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* renamed from: a */
    public static void m19657a(C3760a6 c3760a6) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase m19563a = f29876a.m19563a(true, new C3632T4(C3327C4.m17884d().m17886a()));
            try {
                m19563a.beginTransaction();
                ContentValues contentValues = new ContentValues();
                String m20419e = c3760a6.m20419e();
                String m20416b = c3760a6.m20416b();
                String m20418d = c3760a6.m20418d();
                contentValues.put("stack_trace", m20419e);
                contentValues.put("crash_date", m20416b);
                contentValues.put("crashType", m20418d);
                m19563a.insert("REPORTS", null, contentValues);
                m19563a.setTransactionSuccessful();
                m19563a.endTransaction();
                m19563a.close();
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = m19563a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                    sQLiteDatabase.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: b */
    public static C3760a6 m19658b(int i) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase m19562a = f29876a.m19562a(new C3632T4(C3327C4.m17884d().m17886a()));
            try {
                Cursor rawQuery = m19562a.rawQuery("SELECT * FROM REPORTSWHERE id= " + i + ";", null);
                int i2 = rawQuery.getInt(0);
                String string = rawQuery.getString(1);
                String string2 = rawQuery.getString(2);
                String string3 = rawQuery.getString(3);
                rawQuery.close();
                C3760a6 c3760a6 = new C3760a6(i2, string, string2, string3);
                m19562a.close();
                return c3760a6;
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = m19562a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: c */
    public static Cursor m19660c() {
        C3632T4 c3632t4 = new C3632T4(C3327C4.m17884d().m17886a());
        new ArrayList();
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase m19562a = f29876a.m19562a(c3632t4);
            try {
                Cursor rawQuery = m19562a.rawQuery("SELECT * FROM REPORTS;", null);
                m19562a.close();
                return rawQuery;
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = m19562a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS REPORTS(id INTEGER PRIMARY KEY AUTOINCREMENT , stack_trace TEXT NOT NULL, crash_date TEXT NOT NULL,crashType TEXT NOT NULL );");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* renamed from: b */
    public static List<C3760a6> m19659b() {
        SQLiteDatabase m19562a;
        C3632T4 c3632t4 = new C3632T4(C3327C4.m17884d().m17886a());
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabase = null;
        try {
            m19562a = f29876a.m19562a(c3632t4);
        } catch (Throwable th) {
            th = th;
        }
        try {
            Cursor rawQuery = m19562a.rawQuery("SELECT * FROM REPORTS ;", null);
            if (rawQuery.moveToFirst()) {
                do {
                    arrayList.add(new C3760a6(rawQuery.getInt(0), rawQuery.getString(1), rawQuery.getString(2), rawQuery.getString(3)));
                } while (rawQuery.moveToNext());
            }
            rawQuery.close();
            m19562a.close();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = m19562a;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static Cursor m19655a(int i) {
        SQLiteDatabase m19562a;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            m19562a = f29876a.m19562a(new C3632T4(C3327C4.m17884d().m17886a()));
        } catch (Throwable th) {
            th = th;
        }
        try {
            Cursor rawQuery = m19562a.rawQuery("SELECT * FROM REPORTSWHERE id= " + i + ";", null);
            m19562a.close();
            return rawQuery;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = m19562a;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static void m19656a() {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabase = f29876a.m19563a(true, new C3632T4(C3327C4.m17884d().m17886a()));
            sQLiteDatabase.execSQL("DELETE FROM REPORTS WHERE id >= 0;");
            sQLiteDatabase.close();
        } catch (Throwable th) {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
            }
            throw th;
        }
    }
}
