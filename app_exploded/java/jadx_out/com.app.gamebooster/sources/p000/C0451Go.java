package p000;

/* renamed from: Go */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0451Go extends AbstractC0695KQ {

    /* renamed from: c */
    public final /* synthetic */ int f5248c = 0;

    /* renamed from: d */
    public final C0315Eo f5249d;

    /* renamed from: e */
    public final boolean f5250e;

    /* renamed from: f */
    public final Object f5251f;

    public C0451Go(AbstractC7491jm abstractC7491jm, C0315Eo c0315Eo, InterfaceC10629dZ0 interfaceC10629dZ0, boolean z) {
        super(abstractC7491jm);
        this.f5249d = c0315Eo;
        this.f5251f = interfaceC10629dZ0;
        this.f5250e = z;
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        C0025AN mo8980h;
        C0025AN c0025an;
        switch (this.f5248c) {
            case 0:
                C0025AN c0025an2 = (C0025AN) obj;
                InterfaceC10629dZ0 interfaceC10629dZ0 = ((C0517Ho) this.f5251f).f5991b;
                try {
                    AbstractC12602pe0.m33331F();
                    boolean m31763a = AbstractC7491jm.m31763a(i);
                    AbstractC7491jm abstractC7491jm = this.f7904b;
                    if (c0025an2 == null) {
                        if (m31763a) {
                            abstractC7491jm.m31768g(i, null);
                        }
                    } else if (((InterfaceC1458Vy) c0025an2.m169p()).mo7204j() || AbstractC7491jm.m31765l(i, 8)) {
                        abstractC7491jm.m31768g(i, c0025an2);
                    } else {
                        C0315Eo c0315Eo = this.f5249d;
                        if (!m31763a && (c0025an = interfaceC10629dZ0.get(c0315Eo)) != null) {
                            try {
                                InterfaceC9345Mv1 mo523W = ((InterfaceC1458Vy) c0025an2.m169p()).mo523W();
                                InterfaceC9345Mv1 mo523W2 = ((InterfaceC1458Vy) c0025an.m169p()).mo523W();
                                if (((C13296ts0) mo523W2).f58037c || ((C13296ts0) mo523W2).f58035a >= ((C13296ts0) mo523W).f58035a) {
                                    abstractC7491jm.m31768g(i, c0025an);
                                    c0025an.close();
                                }
                            } finally {
                                c0025an.close();
                            }
                        }
                        mo8980h = this.f5250e ? interfaceC10629dZ0.mo8980h(c0315Eo, c0025an2) : null;
                        if (m31763a) {
                            try {
                                abstractC7491jm.m31769i(1.0f);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (mo8980h != null) {
                            c0025an2 = mo8980h;
                        }
                        abstractC7491jm.m31768g(i, c0025an2);
                        C0025AN.m164h(mo8980h);
                    }
                    return;
                } finally {
                    AbstractC12602pe0.m33331F();
                }
            default:
                C0025AN c0025an3 = (C0025AN) obj;
                AbstractC7491jm abstractC7491jm2 = this.f7904b;
                if (c0025an3 == null) {
                    if (AbstractC7491jm.m31763a(i)) {
                        abstractC7491jm2.m31768g(i, null);
                        return;
                    }
                    return;
                } else {
                    if (AbstractC7491jm.m31764b(i)) {
                        return;
                    }
                    mo8980h = this.f5250e ? ((InterfaceC10629dZ0) this.f5251f).mo8980h(this.f5249d, c0025an3) : null;
                    try {
                        abstractC7491jm2.m31769i(1.0f);
                        if (mo8980h != null) {
                            c0025an3 = mo8980h;
                        }
                        abstractC7491jm2.m31768g(i, c0025an3);
                        return;
                    } finally {
                        C0025AN.m164h(mo8980h);
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0451Go(C0517Ho c0517Ho, AbstractC7491jm abstractC7491jm, C0315Eo c0315Eo, boolean z) {
        super(abstractC7491jm);
        this.f5251f = c0517Ho;
        this.f5249d = c0315Eo;
        this.f5250e = z;
    }
}
