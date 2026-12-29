package com.ironsource;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.S4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3614S4 {

    /* renamed from: a */
    public static final a f29773a = new a(null);

    /* renamed from: b */
    private static final Object f29774b = new Object();

    /* renamed from: com.ironsource.S4$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: a */
    public final SQLiteDatabase m19562a(SQLiteOpenHelper sQLiteOpenHelper) {
        AbstractC10379bz0.m10865q(sQLiteOpenHelper, "sqliteOpenHelper");
        return m19561a(this, false, sQLiteOpenHelper, 1, null);
    }

    /* renamed from: a */
    public static /* synthetic */ SQLiteDatabase m19561a(C3614S4 c3614s4, boolean z, SQLiteOpenHelper sQLiteOpenHelper, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return c3614s4.m19563a(z, sQLiteOpenHelper);
    }

    /* renamed from: a */
    public final SQLiteDatabase m19563a(boolean z, SQLiteOpenHelper sQLiteOpenHelper) {
        SQLiteDatabase readableDatabase;
        AbstractC10379bz0.m10865q(sQLiteOpenHelper, "sqliteOpenHelper");
        synchronized (f29774b) {
            try {
                if (z) {
                    readableDatabase = sQLiteOpenHelper.getWritableDatabase();
                } else {
                    readableDatabase = sQLiteOpenHelper.getReadableDatabase();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return readableDatabase;
    }
}
