package p000;

/* renamed from: P0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1002P0 extends H02 {
    @Override // p000.H02
    /* renamed from: O */
    public final void mo2952O(C1590Y0 c1590y0, C1590Y0 c1590y02) {
        c1590y0.f18183b = c1590y02;
    }

    @Override // p000.H02
    /* renamed from: P */
    public final void mo2953P(C1590Y0 c1590y0, Thread thread) {
        c1590y0.f18182a = thread;
    }

    @Override // p000.H02
    /* renamed from: k */
    public final boolean mo2954k(AbstractC1724a1 abstractC1724a1, C0593J0 c0593j0, C0593J0 c0593j02) {
        synchronized (abstractC1724a1) {
            try {
                if (abstractC1724a1.f19766b != c0593j0) {
                    return false;
                }
                abstractC1724a1.f19766b = c0593j02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.H02
    /* renamed from: l */
    public final boolean mo2955l(AbstractC1724a1 abstractC1724a1, Object obj, Object obj2) {
        synchronized (abstractC1724a1) {
            try {
                if (abstractC1724a1.f19765a != obj) {
                    return false;
                }
                abstractC1724a1.f19765a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.H02
    /* renamed from: m */
    public final boolean mo2956m(AbstractC1724a1 abstractC1724a1, C1590Y0 c1590y0, C1590Y0 c1590y02) {
        synchronized (abstractC1724a1) {
            try {
                if (abstractC1724a1.f19767c != c1590y0) {
                    return false;
                }
                abstractC1724a1.f19767c = c1590y02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
