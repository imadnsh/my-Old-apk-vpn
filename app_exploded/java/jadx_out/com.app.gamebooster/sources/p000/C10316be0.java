package p000;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.view.ViewStructure;

/* renamed from: be0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10316be0 extends EI0 implements InterfaceC9094Ie0 {

    /* renamed from: i */
    public final /* synthetic */ int f21901i;

    /* renamed from: j */
    public final /* synthetic */ Object f21902j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10316be0(Object obj, int i) {
        super(4);
        this.f21901i = i;
        this.f21902j = obj;
    }

    @Override // p000.InterfaceC9094Ie0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f21901i) {
            case 0:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                InterfaceC14145z32 interfaceC14145z32 = (InterfaceC14145z32) this.f21902j;
                AbstractC10379bz0.m10862n(sQLiteQuery);
                interfaceC14145z32.mo3204g(new C11295he0(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
            default:
                int intValue = ((Number) obj).intValue();
                int intValue2 = ((Number) obj2).intValue();
                ((ViewStructure) this.f21902j).setDimens(intValue, intValue2, 0, 0, ((Number) obj3).intValue() - intValue, ((Number) obj4).intValue() - intValue2);
                return Ti2.f14964a;
        }
    }
}
