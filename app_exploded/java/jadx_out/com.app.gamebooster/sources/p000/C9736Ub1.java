package p000;

import android.app.NotificationManager;
import android.database.Cursor;
import kotlin.jvm.functions.Function1;

/* renamed from: Ub1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9736Ub1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ NotificationManager f15592i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9736Ub1(NotificationManager notificationManager) {
        super(1);
        this.f15592i = notificationManager;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        Cursor cursor = c0689kk.f7861a;
        if (cursor.moveToFirst()) {
            do {
                this.f15592i.cancel(c0689kk.m4105a("android_notification_id"));
            } while (cursor.moveToNext());
        }
        return Ti2.f14964a;
    }
}
