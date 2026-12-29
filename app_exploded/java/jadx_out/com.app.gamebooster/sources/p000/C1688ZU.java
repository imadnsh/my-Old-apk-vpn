package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: ZU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1688ZU extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ float f19289i;

    /* renamed from: j */
    public final /* synthetic */ long f19290j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1688ZU(float f, long j) {
        super(1);
        this.f19289i = f;
        this.f19290j = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC0562IW interfaceC0562IW = (InterfaceC0562IW) obj;
        float f = this.f19289i;
        float f2 = 2;
        interfaceC0562IW.mo3596p(this.f19290j, AbstractC12937rh0.m33910d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, interfaceC0562IW.mo1656f0(f) / f2), AbstractC12937rh0.m33910d(C12417oV1.m33005d(interfaceC0562IW.mo3592b()), interfaceC0562IW.mo1656f0(f) / f2), interfaceC0562IW.mo1656f0(f), 3);
        return Ti2.f14964a;
    }
}
