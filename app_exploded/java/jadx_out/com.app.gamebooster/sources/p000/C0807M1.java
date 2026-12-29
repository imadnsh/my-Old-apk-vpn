package p000;

import java.io.Closeable;

/* renamed from: M1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0807M1 extends AbstractC7491jm {

    /* renamed from: b */
    public final /* synthetic */ int f9107b;

    /* renamed from: c */
    public final /* synthetic */ Object f9108c;

    public /* synthetic */ C0807M1(Object obj, int i) {
        this.f9107b = i;
        this.f9108c = obj;
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: d */
    public final void mo1861d() {
        switch (this.f9107b) {
            case 0:
                C1523Wy c1523Wy = (C1523Wy) this.f9108c;
                synchronized (c1523Wy) {
                    AbstractC8978Ga2.m2710o(c1523Wy.m34532e());
                }
                return;
            default:
                try {
                    AbstractC12602pe0.m33331F();
                    C10556d31 c10556d31 = (C10556d31) this.f9108c;
                    synchronized (c10556d31) {
                        try {
                            if (c10556d31.f43046g == this) {
                                c10556d31.f43046g = null;
                                c10556d31.f43045f = null;
                                C10556d31.m28681b(c10556d31.f43042c);
                                c10556d31.f43042c = null;
                                c10556d31.m28689i(3);
                            }
                        } finally {
                        }
                    }
                    return;
                } finally {
                    AbstractC12602pe0.m33331F();
                }
        }
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: f */
    public final void mo223f(Throwable th) {
        switch (this.f9107b) {
            case 0:
                AbstractC10379bz0.m10865q(th, "throwable");
                C1523Wy c1523Wy = (C1523Wy) this.f9108c;
                C12411oS1 c12411oS1 = c1523Wy.f17330h;
                AbstractC10379bz0.m10865q(c12411oS1, "producerContext");
                if (c1523Wy.m34535h(th, c12411oS1.f2892f)) {
                    c1523Wy.f17331i.mo3610d(c12411oS1, th);
                    return;
                }
                return;
            default:
                try {
                    AbstractC12602pe0.m33331F();
                    ((C10556d31) this.f9108c).m28686f(this, th);
                    return;
                } finally {
                    AbstractC12602pe0.m33331F();
                }
        }
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        switch (this.f9107b) {
            case 0:
                C1523Wy c1523Wy = (C1523Wy) this.f9108c;
                C12411oS1 c12411oS1 = c1523Wy.f17330h;
                switch (c1523Wy.f17332j) {
                    case 0:
                        c1523Wy.m8093m(C0025AN.m163g((C0025AN) obj), i, c12411oS1);
                        return;
                    default:
                        c1523Wy.m8093m(obj, i, c12411oS1);
                        return;
                }
            default:
                Closeable closeable = (Closeable) obj;
                try {
                    AbstractC12602pe0.m33331F();
                    ((C10556d31) this.f9108c).m28687g(this, closeable, i);
                    return;
                } finally {
                    AbstractC12602pe0.m33331F();
                }
        }
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: j */
    public final void mo1862j(float f) {
        switch (this.f9107b) {
            case 0:
                ((C1523Wy) this.f9108c).m34536i(f);
                return;
            default:
                try {
                    AbstractC12602pe0.m33331F();
                    ((C10556d31) this.f9108c).m28688h(this, f);
                    return;
                } finally {
                    AbstractC12602pe0.m33331F();
                }
        }
    }
}
