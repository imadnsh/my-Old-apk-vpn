package p000;

import android.database.Cursor;
import kotlin.jvm.functions.Function1;

/* renamed from: sb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13083sb1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f57077i;

    /* renamed from: j */
    public final /* synthetic */ int f57078j;

    /* renamed from: k */
    public final /* synthetic */ C12920rb1 f57079k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13083sb1(int i, int i2, C12920rb1 c12920rb1) {
        super(1);
        this.f57077i = i;
        this.f57078j = i2;
        this.f57079k = c12920rb1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        Cursor cursor = c0689kk.f7861a;
        int count = (cursor.getCount() - this.f57077i) + this.f57078j;
        if (count >= 1) {
            while (cursor.moveToNext()) {
                C12920rb1.m33840a(this.f57079k, c0689kk.m4105a("android_notification_id"), true);
                count--;
                if (count <= 0) {
                    break;
                }
            }
        }
        return Ti2.f14964a;
    }
}
