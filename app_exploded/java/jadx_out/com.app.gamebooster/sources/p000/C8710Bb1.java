package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Bb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8710Bb1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f1169i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8710Bb1(YE1 ye1) {
        super(1);
        this.f1169i = ye1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        this.f1169i.f18428a = !c0689kk.f7861a.moveToFirst() ? null : Integer.valueOf(c0689kk.m4105a("android_notification_id"));
        return Ti2.f14964a;
    }
}
