package p000;

import android.database.Cursor;

/* renamed from: KK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0689KK {

    /* renamed from: a */
    public final Cursor f7861a;

    public C0689KK(Cursor cursor) {
        AbstractC10379bz0.m10865q(cursor, "_cursor");
        this.f7861a = cursor;
    }

    /* renamed from: a */
    public final int m4105a(String str) {
        Cursor cursor = this.f7861a;
        return cursor.getInt(cursor.getColumnIndex(str));
    }

    /* renamed from: b */
    public final String m4106b(String str) {
        Cursor cursor = this.f7861a;
        int columnIndex = cursor.getColumnIndex(str);
        if (cursor.isNull(columnIndex)) {
            return null;
        }
        return cursor.getString(columnIndex);
    }

    /* renamed from: c */
    public final String m4107c(String str) {
        Cursor cursor = this.f7861a;
        String string = cursor.getString(cursor.getColumnIndex(str));
        AbstractC10379bz0.m10864p(string, "getString(...)");
        return string;
    }
}
