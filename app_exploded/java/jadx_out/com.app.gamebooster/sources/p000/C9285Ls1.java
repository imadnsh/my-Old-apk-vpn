package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: Ls1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9285Ls1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ long f8988i;

    /* renamed from: j */
    public final /* synthetic */ F12 f8989j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC10548d02 f8990k;

    /* renamed from: l */
    public final /* synthetic */ InterfaceC10548d02 f8991l;

    /* renamed from: m */
    public final /* synthetic */ InterfaceC10548d02 f8992m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC10548d02 f8993n;

    /* renamed from: o */
    public final /* synthetic */ float f8994o;

    /* renamed from: p */
    public final /* synthetic */ long f8995p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9285Ls1(long j, F12 f12, C10694dv0 c10694dv0, C10694dv0 c10694dv02, C10694dv0 c10694dv03, C10694dv0 c10694dv04, float f, long j2) {
        super(1);
        this.f8988i = j;
        this.f8989j = f12;
        this.f8990k = c10694dv0;
        this.f8991l = c10694dv02;
        this.f8992m = c10694dv03;
        this.f8993n = c10694dv04;
        this.f8994o = f;
        this.f8995p = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        InterfaceC0562IW interfaceC0562IW = (InterfaceC0562IW) obj;
        long j = this.f8988i;
        F12 f12 = this.f8989j;
        AbstractC9393Ns1.m5052b(interfaceC0562IW, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 360.0f, j, f12);
        float floatValue = (((Number) this.f8990k.getValue()).floatValue() * 216.0f) % 360.0f;
        float floatValue2 = ((Number) this.f8991l.getValue()).floatValue();
        InterfaceC10548d02 interfaceC10548d02 = this.f8992m;
        float abs = Math.abs(floatValue2 - ((Number) interfaceC10548d02.getValue()).floatValue());
        float floatValue3 = ((Number) interfaceC10548d02.getValue()).floatValue() + ((Number) this.f8993n.getValue()).floatValue() + (floatValue - 90.0f);
        if (f12.f3921c == 0) {
            f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        } else {
            f = ((this.f8994o / (AbstractC9393Ns1.f10499b / 2)) * 57.29578f) / 2.0f;
        }
        AbstractC9393Ns1.m5052b(interfaceC0562IW, floatValue3 + f, Math.max(abs, 0.1f), this.f8995p, f12);
        return Ti2.f14964a;
    }
}
