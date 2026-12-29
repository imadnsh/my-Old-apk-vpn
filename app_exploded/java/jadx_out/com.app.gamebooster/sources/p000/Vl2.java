package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Vl2 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f16467i;

    /* renamed from: j */
    public final /* synthetic */ Wl2 f16468j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Vl2(Wl2 wl2, int i) {
        super(1);
        this.f16467i = i;
        this.f16468j = wl2;
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [EI0, te0] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16467i) {
            case 0:
                Wl2 wl2 = this.f16468j;
                wl2.f17168d = true;
                wl2.f17170f.invoke();
                return Ti2.f14964a;
            default:
                InterfaceC0562IW interfaceC0562IW = (InterfaceC0562IW) obj;
                Wl2 wl22 = this.f16468j;
                C9210Ki0 c9210Ki0 = wl22.f17166b;
                float f = wl22.f17175k;
                float f2 = wl22.f17176l;
                C0495HS mo3594h0 = interfaceC0562IW.mo3594h0();
                long m3158G = mo3594h0.m3158G();
                mo3594h0.m3155B().mo28761n();
                try {
                    ((Q71) mo3594h0.f5793a).m5909y(f, f2, 0L);
                    c9210Ki0.mo4163a(interfaceC0562IW);
                    mo3594h0.m3155B().mo28755h();
                    mo3594h0.m3172V(m3158G);
                    return Ti2.f14964a;
                } catch (Throwable th) {
                    mo3594h0.m3155B().mo28755h();
                    mo3594h0.m3172V(m3158G);
                    throw th;
                }
        }
    }
}
