package p000;

import android.app.NotificationManager;
import kotlin.jvm.functions.Function1;

/* renamed from: Sb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9628Sb1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ NotificationManager f13999i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9628Sb1(NotificationManager notificationManager) {
        super(1);
        this.f13999i = notificationManager;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        while (c0689kk.f7861a.moveToNext()) {
            int m4105a = c0689kk.m4105a("android_notification_id");
            if (m4105a != -1) {
                this.f13999i.cancel(m4105a);
            }
        }
        return Ti2.f14964a;
    }
}
