package p000;

import java.util.concurrent.Executor;

/* renamed from: FM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0351FM implements InterfaceC13460us1 {

    /* renamed from: a */
    public final C9960Yf0 f4172a;

    /* renamed from: b */
    public final Executor f4173b;

    /* renamed from: c */
    public final InterfaceC10519cr0 f4174c;

    /* renamed from: d */
    public final GU1 f4175d;

    /* renamed from: e */
    public final EnumC0099BV f4176e;

    /* renamed from: f */
    public final boolean f4177f;

    /* renamed from: g */
    public final InterfaceC13460us1 f4178g;

    /* renamed from: h */
    public final int f4179h;

    /* renamed from: i */
    public final T41 f4180i;

    public C0351FM(C9960Yf0 c9960Yf0, Executor executor, InterfaceC10519cr0 interfaceC10519cr0, GU1 gu1, EnumC0099BV enumC0099BV, boolean z, InterfaceC13460us1 interfaceC13460us1, int i, T41 t41) {
        AbstractC10379bz0.m10865q(c9960Yf0, "byteArrayPool");
        AbstractC10379bz0.m10865q(executor, "executor");
        AbstractC10379bz0.m10865q(interfaceC10519cr0, "imageDecoder");
        AbstractC10379bz0.m10865q(gu1, "progressiveJpegConfig");
        AbstractC10379bz0.m10865q(enumC0099BV, "downsampleMode");
        AbstractC10379bz0.m10865q(interfaceC13460us1, "inputProducer");
        AbstractC10379bz0.m10865q(t41, "closeableReferenceFactory");
        this.f4172a = c9960Yf0;
        this.f4173b = executor;
        this.f4174c = interfaceC10519cr0;
        this.f4175d = gu1;
        this.f4176e = enumC0099BV;
        this.f4177f = z;
        this.f4178g = interfaceC13460us1;
        this.f4179h = i;
        this.f4180i = t41;
    }

    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        C0351FM c0351fm;
        InterfaceC13623vs1 interfaceC13623vs12;
        AbstractC7491jm c0090bm;
        AbstractC10379bz0.m10865q(abstractC7491jm, "consumer");
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "context");
        AbstractC12602pe0.m33331F();
        C9120Ir0 c9120Ir0 = ((C0249Dm) interfaceC13623vs1).f2887a;
        if (Ck2.m1381c(c9120Ir0.f6636b) || C9174Jr0.m3915c(c9120Ir0.f6636b)) {
            c0351fm = this;
            interfaceC13623vs12 = interfaceC13623vs1;
            c0090bm = new C0090BM(c0351fm, abstractC7491jm, interfaceC13623vs12, new C9771Us1(this.f4172a), this.f4175d, this.f4179h);
        } else {
            c0090bm = new C0024AM(this, abstractC7491jm, interfaceC13623vs1, this.f4179h);
            c0351fm = this;
            interfaceC13623vs12 = interfaceC13623vs1;
        }
        c0351fm.f4178g.mo1850b(c0090bm, interfaceC13623vs12);
    }
}
