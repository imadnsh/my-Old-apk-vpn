package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class G00 extends AbstractC0695KQ {

    /* renamed from: c */
    public final InterfaceC10629dZ0 f4722c;

    /* renamed from: d */
    public final C13231tU1 f4723d;

    /* renamed from: e */
    public final boolean f4724e;

    /* renamed from: f */
    public final boolean f4725f;

    public G00(AbstractC7491jm abstractC7491jm, InterfaceC10629dZ0 interfaceC10629dZ0, C13231tU1 c13231tU1, boolean z) {
        super(abstractC7491jm);
        this.f4722c = interfaceC10629dZ0;
        this.f4723d = c13231tU1;
        this.f4724e = z;
        this.f4725f = true;
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        F00 f00 = (F00) obj;
        try {
            AbstractC12602pe0.m33331F();
            boolean m31764b = AbstractC7491jm.m31764b(i);
            AbstractC7491jm abstractC7491jm = this.f7904b;
            if (!m31764b && f00 != null) {
                if (!((i & 10) != 0)) {
                    f00.m2053H();
                    if (f00.f3894b != C10845er0.f44427c) {
                        C0025AN m163g = C0025AN.m163g(f00.f3893a);
                        if (m163g != null) {
                            try {
                                C0025AN mo8980h = (this.f4725f && this.f4724e) ? this.f4722c.mo8980h(this.f4723d, m163g) : null;
                                if (mo8980h != null) {
                                    try {
                                        F00 f002 = new F00(mo8980h);
                                        f002.m2054g(f00);
                                        try {
                                            abstractC7491jm.m31769i(1.0f);
                                            abstractC7491jm.m31768g(i, f002);
                                            return;
                                        } finally {
                                            f002.close();
                                        }
                                    } finally {
                                        mo8980h.close();
                                    }
                                }
                            } finally {
                                m163g.close();
                            }
                        }
                        abstractC7491jm.m31768g(i, f00);
                        return;
                    }
                }
            }
            abstractC7491jm.m31768g(i, f00);
        } finally {
            AbstractC12602pe0.m33331F();
        }
    }
}
