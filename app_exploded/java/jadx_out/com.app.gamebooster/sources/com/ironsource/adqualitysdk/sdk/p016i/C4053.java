package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Υ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4053 {

    /* renamed from: ﻐ */
    public static final String[] f31601;

    /* renamed from: ﾒ */
    public final SQLiteDatabase f31605;

    /* renamed from: ﾇ */
    public static final String f31604 = StringFog.decrypt("3HWVw/SaIrc=\n", "twPKsID1UNI=\n");

    /* renamed from: ｋ */
    public static final String f31603 = StringFog.decrypt("pjyq\n", "zVnTbXi4B9k=\n");

    /* renamed from: ﻛ */
    public static final String f31602 = StringFog.decrypt("6Doj\n", "nltPc7Sa3XQ=\n");

    static {
        StringFog.decrypt("kDbWlNcTK9mwEe7QzzUB0LwT9rTnEivXuBby\n", "2WWX8IZmSrU=\n");
        f31601 = new String[]{StringFog.decrypt("LESX\n", "RyHu7VIqrMw=\n"), StringFog.decrypt("j0XT\n", "+SS/SrDVor0=\n")};
    }

    public C4053(Context context, String str) {
        this.f31605 = new C4075(context, str).getWritableDatabase();
    }

    /* renamed from: ﾇ */
    public final synchronized int m20635(String str) {
        Cursor cursor = null;
        try {
            cursor = this.f31605.query(f31604, new String[]{StringFog.decrypt("cO+SPxeEwEZfiQ==\n", "M6DHcUOstic=\n")}, StringFog.decrypt("Ot8BiYB9PcFxhQ==\n", "Ubp4qcw0doQ=\n"), new String[]{str.replace('*', '%')}, null, null, null);
            if (cursor == null || !cursor.moveToFirst()) {
                if (cursor != null) {
                    cursor.close();
                }
                return 0;
            }
            int i = cursor.getInt(0);
            cursor.close();
            return i;
        } finally {
        }
    }

    /* renamed from: ﾒ */
    public final synchronized void m20638(String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(f31602, str2);
        SQLiteDatabase sQLiteDatabase = this.f31605;
        String str3 = f31604;
        if (sQLiteDatabase.update(str3, contentValues, StringFog.decrypt("LQRwk8d+Kg==\n", "RmEJs/peFeA=\n"), new String[]{str}) == 0) {
            contentValues.put(f31603, str);
            this.f31605.replace(str3, null, contentValues);
        }
    }

    /* renamed from: ﾒ */
    public final synchronized String m20636(String str) {
        Cursor cursor = null;
        try {
            Cursor query = this.f31605.query(f31604, f31601, StringFog.decrypt("qNnBrchvZQ==\n", "w7y4jfVPWuc=\n"), new String[]{str}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToNext()) {
                        String string = query.getString(query.getColumnIndexOrThrow(f31602));
                        query.close();
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: ﾒ */
    public final synchronized HashMap m20637(String str, int i) {
        HashMap hashMap;
        Cursor cursor = null;
        try {
            cursor = this.f31605.query(f31604, f31601, StringFog.decrypt("7QM4d3P84PGmWQ==\n", "hmZBVz+1q7Q=\n"), new String[]{str.replace('*', '%')}, null, null, null, i <= 0 ? null : Integer.toString(i));
            hashMap = new HashMap();
            while (cursor != null) {
                if (!cursor.moveToNext()) {
                    break;
                }
                try {
                    hashMap.put(cursor.getString(cursor.getColumnIndexOrThrow(f31603)), cursor.getString(cursor.getColumnIndexOrThrow(f31602)));
                } catch (IllegalArgumentException unused) {
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } finally {
        }
        return hashMap;
    }
}
