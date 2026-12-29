package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;

/* renamed from: ae0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10153ae0 implements SQLiteDatabase.CursorFactory {

    /* renamed from: a */
    public final /* synthetic */ int f20197a;

    /* renamed from: b */
    public final /* synthetic */ Object f20198b;

    public /* synthetic */ C10153ae0(Object obj, int i) {
        this.f20197a = i;
        this.f20198b = obj;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        switch (this.f20197a) {
            case 0:
                InterfaceC14145z32 interfaceC14145z32 = (InterfaceC14145z32) this.f20198b;
                AbstractC10379bz0.m10862n(sQLiteQuery);
                interfaceC14145z32.mo3204g(new C11295he0(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            default:
                return (Cursor) ((C10316be0) this.f20198b).invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
        }
    }
}
