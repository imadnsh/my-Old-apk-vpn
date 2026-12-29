package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HR1 implements InterfaceC10349bp0, InterfaceC10177am0, InterfaceC10839ep0, InterfaceC9972Yl0, InterfaceC9810Vl0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f5777a;

    /* renamed from: b */
    public final C7875pD f5778b;

    /* renamed from: c */
    public final C14201zR1 f5779c;

    /* renamed from: d */
    public final InterfaceC11817kp0 f5780d;

    /* renamed from: e */
    public final F20 f5781e;

    /* renamed from: f */
    public C14039yR1 f5782f;

    /* renamed from: g */
    public C7791oD f5783g;

    /* renamed from: h */
    public boolean f5784h;

    /* renamed from: i */
    public boolean f5785i;

    public HR1(InterfaceC9864Wl0 interfaceC9864Wl0, C7875pD c7875pD, C14201zR1 c14201zR1, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(c14201zR1, "_sessionModelStore");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f5777a = interfaceC9864Wl0;
        this.f5778b = c7875pD;
        this.f5779c = c14201zR1;
        this.f5780d = interfaceC11817kp0;
        this.f5781e = new F20();
    }

    @Override // p000.InterfaceC9972Yl0
    /* renamed from: a */
    public final Long mo3145a() {
        C7791oD c7791oD;
        C14039yR1 c14039yR1 = this.f5782f;
        if (c14039yR1 == null || (c7791oD = this.f5783g) == null || !c14039yR1.isValid()) {
            return null;
        }
        return Long.valueOf(c7791oD.getSessionFocusTimeout());
    }

    @Override // p000.InterfaceC9972Yl0
    /* renamed from: b */
    public final void mo3146b() {
        m3147c();
    }

    /* renamed from: c */
    public final void m3147c() {
        C14039yR1 c14039yR1 = this.f5782f;
        if (c14039yR1 != null && c14039yR1.isValid()) {
            long activeDuration = c14039yR1.getActiveDuration();
            PS0.m5634a("SessionService.backgroundRun: Session ended. activeDuration: " + activeDuration, null);
            Q01.m5827y(c14039yR1, "isValid", false, 12);
            this.f5781e.m2065a(new CR1(activeDuration));
            Q01.m5815D(c14039yR1, "activeDuration", 0L);
        }
    }

    @Override // p000.InterfaceC10177am0
    /* renamed from: e */
    public final void mo3148e() {
        this.f5782f = (C14039yR1) this.f5779c.m32482a();
        this.f5783g = (C7791oD) this.f5778b.m32482a();
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: g */
    public final void mo3149g() {
        ((C9032Ha2) this.f5780d).getClass();
        LV1.m4370Z(new GR1(this, System.currentTimeMillis()));
    }

    @Override // p000.InterfaceC12463om0
    /* renamed from: i */
    public final void mo2069i(Object obj) {
        InterfaceC10032Zo0 interfaceC10032Zo0 = (InterfaceC10032Zo0) obj;
        this.f5781e.mo2069i(interfaceC10032Zo0);
        if (this.f5784h) {
            interfaceC10032Zo0.mo5689q();
        }
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: p */
    public final void mo3150p(boolean z) {
        LV1.m4370Z(new FR1(this, z, System.currentTimeMillis()));
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f5777a).m24992b(this);
    }
}
