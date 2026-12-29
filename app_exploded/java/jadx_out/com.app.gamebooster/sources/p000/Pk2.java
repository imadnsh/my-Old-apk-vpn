package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Pk2 implements InterfaceC10839ep0, InterfaceC10032Zo0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f11824a;

    /* renamed from: b */
    public final InterfaceC10349bp0 f11825b;

    /* renamed from: c */
    public final InterfaceC9976Yn0 f11826c;

    /* renamed from: d */
    public final C7875pD f11827d;

    /* renamed from: e */
    public final C9280Lq0 f11828e;

    public Pk2(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC10349bp0 interfaceC10349bp0, InterfaceC9976Yn0 interfaceC9976Yn0, C7875pD c7875pD, C9280Lq0 c9280Lq0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC10349bp0, "_sessionService");
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "_operationRepo");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        this.f11824a = interfaceC9864Wl0;
        this.f11825b = interfaceC10349bp0;
        this.f11826c = interfaceC9976Yn0;
        this.f11827d = c7875pD;
        this.f11828e = c9280Lq0;
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: e */
    public final void mo5687e(long j) {
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: f */
    public final void mo5688f() {
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: q */
    public final void mo5689q() {
        C11645jm0 c11645jm0 = C11645jm0.f50358a;
        C9280Lq0 c9280Lq0 = this.f11828e;
        String onesignalId = ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId();
        c11645jm0.getClass();
        if (C11645jm0.m31772b(onesignalId) || !((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f11824a).m24995e()) {
            return;
        }
        H02.m2946u(this.f11826c, new XF1(((C7791oD) this.f11827d.m32482a()).getAppId(), ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId(), ((C9226Kq0) c9280Lq0.m32482a()).getExternalId()));
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        ((HR1) this.f11825b).mo2069i(this);
    }
}
