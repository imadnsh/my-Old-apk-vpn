package p000;

/* renamed from: Ty */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1326Ty extends AbstractC8565zN {

    /* renamed from: d */
    public C0173Cc f15098d;

    /* renamed from: e */
    public boolean f15099e;

    @Override // p000.InterfaceC1458Vy
    /* renamed from: E */
    public final synchronized int mo522E() {
        C0173Cc c0173Cc;
        c0173Cc = this.f15098d;
        return c0173Cc == null ? 0 : c0173Cc.f2084a.m16106j();
    }

    @Override // p000.InterfaceC1458Vy, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                C0173Cc c0173Cc = this.f15098d;
                if (c0173Cc == null) {
                    return;
                }
                this.f15098d = null;
                synchronized (c0173Cc) {
                    C0025AN.m164h(c0173Cc.f2085b);
                    c0173Cc.f2085b = null;
                    C0025AN.m165i(c0173Cc.f2086c);
                    c0173Cc.f2086c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC1458Vy, p000.InterfaceC11497ir0
    public final synchronized int getHeight() {
        C0173Cc c0173Cc;
        c0173Cc = this.f15098d;
        return c0173Cc == null ? 0 : c0173Cc.f2084a.m16104h();
    }

    @Override // p000.InterfaceC1458Vy, p000.InterfaceC11497ir0
    public final synchronized int getWidth() {
        C0173Cc c0173Cc;
        c0173Cc = this.f15098d;
        return c0173Cc == null ? 0 : c0173Cc.f2084a.m16107k();
    }

    @Override // p000.InterfaceC1458Vy
    public final synchronized boolean isClosed() {
        return this.f15098d == null;
    }

    @Override // p000.AbstractC6779im, p000.InterfaceC1458Vy
    /* renamed from: j */
    public final boolean mo7204j() {
        return this.f15099e;
    }
}
