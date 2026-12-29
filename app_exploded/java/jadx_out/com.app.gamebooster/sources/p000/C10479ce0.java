package p000;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import java.util.List;

/* renamed from: ce0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10479ce0 implements InterfaceC13494v32 {

    /* renamed from: c */
    public static final String[] f22657c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: d */
    public static final String[] f22658d = new String[0];

    /* renamed from: a */
    public final SQLiteDatabase f22659a;

    /* renamed from: b */
    public final List f22660b;

    public C10479ce0(SQLiteDatabase sQLiteDatabase) {
        this.f22659a = sQLiteDatabase;
        this.f22660b = sQLiteDatabase.getAttachedDbs();
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: L */
    public final A32 mo11074L(String str) {
        SQLiteStatement compileStatement = this.f22659a.compileStatement(str);
        AbstractC10379bz0.m10864p(compileStatement, "delegate.compileStatement(sql)");
        return new C11458ie0(compileStatement);
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: S */
    public final Cursor mo11075S(InterfaceC14145z32 interfaceC14145z32, CancellationSignal cancellationSignal) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.query", interfaceC14145z32.mo3200c()) : null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.f22659a;
                String mo3200c = interfaceC14145z32.mo3200c();
                String[] strArr = f22658d;
                C10153ae0 c10153ae0 = new C10153ae0(interfaceC14145z32, 0);
                AbstractC10379bz0.m10865q(mo3200c, "sql");
                Cursor rawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(c10153ae0, mo3200c, strArr, null, cancellationSignal);
                AbstractC10379bz0.m10864p(rawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
                if (mo31093w != null) {
                    mo31093w.mo31071a(EnumC7236l3.OK);
                }
                if (mo31093w != null) {
                    mo31093w.mo31075e();
                }
                return rawQueryWithFactory;
            } catch (Exception e) {
                if (mo31093w == null) {
                    throw e;
                }
                mo31093w.mo31071a(EnumC7236l3.INTERNAL_ERROR);
                mo31093w.mo31078h(e);
                throw e;
            }
        } finally {
        }
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: V */
    public final Cursor mo11076V(String str) {
        AbstractC10379bz0.m10865q(str, "query");
        return mo11081l(new HU1(str));
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: b0 */
    public final boolean mo11077b0() {
        return this.f22659a.inTransaction();
    }

    /* renamed from: c */
    public final void m11078c(Object[] objArr) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.query", "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)") : null;
        try {
            try {
                this.f22659a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
                if (mo31093w != null) {
                    mo31093w.mo31071a(EnumC7236l3.OK);
                }
            } catch (SQLException e) {
                if (mo31093w != null) {
                    mo31093w.mo31071a(EnumC7236l3.INTERNAL_ERROR);
                    mo31093w.mo31078h(e);
                }
                throw e;
            }
        } finally {
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f22659a.close();
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: e0 */
    public final boolean mo11079e0() {
        SQLiteDatabase sQLiteDatabase = this.f22659a;
        AbstractC10379bz0.m10865q(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    @Override // p000.InterfaceC13494v32
    public final boolean isOpen() {
        return this.f22659a.isOpen();
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: k */
    public final void mo11080k() {
        this.f22659a.beginTransaction();
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: l */
    public final Cursor mo11081l(InterfaceC14145z32 interfaceC14145z32) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.query", interfaceC14145z32.mo3200c()) : null;
        try {
            try {
                Cursor rawQueryWithFactory = this.f22659a.rawQueryWithFactory(new C10153ae0(new C10316be0(interfaceC14145z32, 0), 1), interfaceC14145z32.mo3200c(), f22658d, null);
                AbstractC10379bz0.m10864p(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
                if (mo31093w != null) {
                    mo31093w.mo31071a(EnumC7236l3.OK);
                }
                return rawQueryWithFactory;
            } catch (Exception e) {
                if (mo31093w != null) {
                    mo31093w.mo31071a(EnumC7236l3.INTERNAL_ERROR);
                    mo31093w.mo31078h(e);
                }
                throw e;
            }
        } finally {
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
        }
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: m */
    public final void mo11082m(String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.query", str) : null;
        try {
            try {
                AbstractC10379bz0.m10865q(str, "sql");
                this.f22659a.execSQL(str);
                if (mo31093w != null) {
                    mo31093w.mo31071a(EnumC7236l3.OK);
                }
            } catch (SQLException e) {
                if (mo31093w != null) {
                    mo31093w.mo31071a(EnumC7236l3.INTERNAL_ERROR);
                    mo31093w.mo31078h(e);
                }
                throw e;
            }
        } finally {
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
        }
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: t */
    public final void mo11083t() {
        this.f22659a.setTransactionSuccessful();
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: u */
    public final void mo11084u() {
        this.f22659a.beginTransactionNonExclusive();
    }

    @Override // p000.InterfaceC13494v32
    /* renamed from: x */
    public final void mo11085x() {
        this.f22659a.endTransaction();
    }
}
