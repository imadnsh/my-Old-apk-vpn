package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.functions.Function1;

/* renamed from: Hb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9034Hb1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f5863i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9034Hb1(YE1 ye1) {
        super(1);
        this.f5863i = ye1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        if (c0689kk.f7861a.moveToFirst()) {
            this.f5863i.f18428a = c0689kk.m4106b(FirebaseAnalytics.Param.GROUP_ID);
        }
        return Ti2.f14964a;
    }
}
