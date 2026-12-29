package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ϟ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4075 extends SQLiteOpenHelper {
    public C4075(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!sQLiteDatabase.isReadOnly()) {
            sQLiteDatabase.execSQL(StringFog.decrypt("nr3tP11eB+6hnckRd3F446uWkTde\n", "zu+seBAfJ4g=\n"));
        }
        sQLiteDatabase.execSQL(StringFog.decrypt("7iQ6bFm0vEbsNDNoLbjaMuM5Kw1IqdVB+SVfRnuu72bCBBoFZpTlMvkzJ3ktoc5b4DctdC262UuB\nVglMYdHIV/UiVg==\n", "rXZ/LQ3xnBI=\n"));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
