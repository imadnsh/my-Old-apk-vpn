package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: yb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14060yb1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ String f61287i;

    /* renamed from: j */
    public final /* synthetic */ TE1 f61288j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14060yb1(String str, TE1 te1) {
        super(1);
        this.f61287i = str;
        this.f61288j = te1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        if (c0689kk.f7861a.moveToFirst()) {
            PS0.m5634a("Notification notValidOrDuplicated with id duplicated, duplicate FCM message received, skip processing of " + this.f61287i, null);
            this.f61288j.f14597a = true;
        }
        return Ti2.f14964a;
    }
}
