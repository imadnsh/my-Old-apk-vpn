package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Eb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8872Eb1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f3517i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8872Eb1(YE1 ye1) {
        super(1);
        this.f3517i = ye1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        if (c0689kk.f7861a.moveToFirst()) {
            this.f3517i.f18428a = Integer.valueOf(c0689kk.m4105a("android_notification_id"));
        }
        return Ti2.f14964a;
    }
}
