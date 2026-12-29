package p000;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* renamed from: fe0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10969fe0 extends SQLiteOpenHelper {

    /* renamed from: h */
    public static final /* synthetic */ int f45087h = 0;

    /* renamed from: a */
    public final Context f45088a;

    /* renamed from: b */
    public final Ow2 f45089b;

    /* renamed from: c */
    public final CK0 f45090c;

    /* renamed from: d */
    public final boolean f45091d;

    /* renamed from: e */
    public boolean f45092e;

    /* renamed from: f */
    public final C11990ls1 f45093f;

    /* renamed from: g */
    public boolean f45094g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10969fe0(Context context, String str, final Ow2 ow2, final CK0 ck0, boolean z) {
        super(context, str, null, ck0.f1789a, new DatabaseErrorHandler() { // from class: de0
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                AbstractC10379bz0.m10865q(CK0.this, "$callback");
                int i = C10969fe0.f45087h;
                AbstractC10379bz0.m10864p(sQLiteDatabase, "dbObj");
                C10479ce0 m3481f0 = IK1.m3481f0(ow2, sQLiteDatabase);
                AbstractC6925S.m30751h("SupportSQLite", "Corruption reported by sqlite on database: " + m3481f0 + ".path");
                SQLiteDatabase sQLiteDatabase2 = m3481f0.f22659a;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        CK0.m1146c(path);
                        return;
                    }
                    return;
                }
                List list = null;
                try {
                    try {
                        list = m3481f0.f22660b;
                    } finally {
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                AbstractC10379bz0.m10864p(obj, "p.second");
                                CK0.m1146c((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                CK0.m1146c(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    m3481f0.close();
                } catch (IOException unused2) {
                }
                if (list != null) {
                    return;
                }
            }
        });
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(ck0, "callback");
        this.f45088a = context;
        this.f45089b = ow2;
        this.f45090c = ck0;
        this.f45091d = z;
        String m35719e = str == null ? AbstractC8432xM.m35719e("randomUUID().toString()") : str;
        File cacheDir = context.getCacheDir();
        AbstractC10379bz0.m10864p(cacheDir, "context.cacheDir");
        this.f45093f = new C11990ls1(cacheDir, m35719e, false);
    }

    /* renamed from: c */
    public final InterfaceC13494v32 m29494c(boolean z) {
        C11990ls1 c11990ls1 = this.f45093f;
        try {
            c11990ls1.m32336a((this.f45094g || getDatabaseName() == null) ? false : true);
            this.f45092e = false;
            SQLiteDatabase m29496g = m29496g(z);
            if (!this.f45092e) {
                C10479ce0 m3481f0 = IK1.m3481f0(this.f45089b, m29496g);
                c11990ls1.m32337b();
                return m3481f0;
            }
            close();
            InterfaceC13494v32 m29494c = m29494c(z);
            c11990ls1.m32337b();
            return m29494c;
        } catch (Throwable th) {
            c11990ls1.m32337b();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        C11990ls1 c11990ls1 = this.f45093f;
        try {
            c11990ls1.m32336a(c11990ls1.f51917a);
            super.close();
            this.f45089b.f11278a = null;
            this.f45094g = false;
        } finally {
            c11990ls1.m32337b();
        }
    }

    /* renamed from: e */
    public final SQLiteDatabase m29495e(boolean z) {
        if (z) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            AbstractC10379bz0.m10864p(writableDatabase, "{\n                super.…eDatabase()\n            }");
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        AbstractC10379bz0.m10864p(readableDatabase, "{\n                super.…eDatabase()\n            }");
        return readableDatabase;
    }

    /* renamed from: g */
    public final SQLiteDatabase m29496g(boolean z) {
        File parentFile;
        String databaseName = getDatabaseName();
        Context context = this.f45088a;
        if (databaseName != null && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                AbstractC6925S.m30769z("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return m29495e(z);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return m29495e(z);
            } catch (Throwable th) {
                super.close();
                if (th instanceof C10806ee0) {
                    C10806ee0 c10806ee0 = th;
                    int m4582A = AbstractC0804Lz.m4582A(c10806ee0.f44276a);
                    Throwable th2 = c10806ee0.f44277b;
                    if (m4582A == 0 || m4582A == 1 || m4582A == 2 || m4582A == 3) {
                        throw th2;
                    }
                    if (!(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else {
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                    if (databaseName == null || !this.f45091d) {
                        throw th;
                    }
                }
                context.deleteDatabase(databaseName);
                try {
                    return m29495e(z);
                } catch (C10806ee0 e) {
                    throw e.f44277b;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        AbstractC10379bz0.m10865q(sQLiteDatabase, "db");
        try {
            CK0 ck0 = this.f45090c;
            IK1.m3481f0(this.f45089b, sQLiteDatabase);
            ck0.getClass();
        } catch (Throwable th) {
            throw new C10806ee0(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        AbstractC10379bz0.m10865q(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.f45090c.m1154i(IK1.m3481f0(this.f45089b, sQLiteDatabase));
        } catch (Throwable th) {
            throw new C10806ee0(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        AbstractC10379bz0.m10865q(sQLiteDatabase, "db");
        this.f45092e = true;
        try {
            this.f45090c.m1156k(IK1.m3481f0(this.f45089b, sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new C10806ee0(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        AbstractC10379bz0.m10865q(sQLiteDatabase, "db");
        if (!this.f45092e) {
            try {
                this.f45090c.m1155j(IK1.m3481f0(this.f45089b, sQLiteDatabase));
            } catch (Throwable th) {
                throw new C10806ee0(5, th);
            }
        }
        this.f45094g = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        AbstractC10379bz0.m10865q(sQLiteDatabase, "sqLiteDatabase");
        this.f45092e = true;
        try {
            this.f45090c.m1156k(IK1.m3481f0(this.f45089b, sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new C10806ee0(3, th);
        }
    }
}
