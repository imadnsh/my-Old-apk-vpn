package p000;

import android.database.sqlite.SQLiteStatement;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;

/* renamed from: ie0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11458ie0 extends C11295he0 implements A32 {

    /* renamed from: b */
    public final SQLiteStatement f47218b;

    public C11458ie0(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f47218b = sQLiteStatement;
    }

    @Override // p000.A32
    /* renamed from: F */
    public final long mo75F() {
        SQLiteStatement sQLiteStatement = this.f47218b;
        String sQLiteStatement2 = sQLiteStatement.toString();
        String substring = sQLiteStatement2.substring(sQLiteStatement2.indexOf(58) + 2);
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.query", substring) : null;
        try {
            try {
                long executeInsert = sQLiteStatement.executeInsert();
                if (mo31093w != null) {
                    mo31093w.mo31071a(EnumC7236l3.OK);
                }
                return executeInsert;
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

    @Override // p000.A32
    /* renamed from: n */
    public final int mo76n() {
        SQLiteStatement sQLiteStatement = this.f47218b;
        String sQLiteStatement2 = sQLiteStatement.toString();
        String substring = sQLiteStatement2.substring(sQLiteStatement2.indexOf(58) + 2);
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.query", substring) : null;
        try {
            try {
                int executeUpdateDelete = sQLiteStatement.executeUpdateDelete();
                if (mo31093w != null) {
                    mo31093w.mo31071a(EnumC7236l3.OK);
                }
                return executeUpdateDelete;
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
}
