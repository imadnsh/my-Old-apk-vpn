package p000;

import android.location.Location;
import kotlin.jvm.functions.Function1;

/* renamed from: Uh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9748Uh0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ C9532Qh0 f15647i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9748Uh0(C9532Qh0 c9532Qh0) {
        super(1);
        this.f15647i = c9532Qh0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TQ0 tq0 = (TQ0) obj;
        AbstractC10379bz0.m10865q(tq0, "it");
        Location location = this.f15647i.f12608h;
        AbstractC10379bz0.m10862n(location);
        tq0.m7001b(location);
        return Ti2.f14964a;
    }
}
