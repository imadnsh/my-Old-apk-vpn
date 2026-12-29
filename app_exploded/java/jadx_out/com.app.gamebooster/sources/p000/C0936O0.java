package p000;

/* renamed from: O0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0936O0 extends AbstractC0067B0 {
    @Override // p000.AbstractC0067B0
    /* renamed from: a */
    public final boolean mo414a(AbstractC1657Z0 abstractC1657Z0, C0530I0 c0530i0, C0530I0 c0530i02) {
        C0530I0 c0530i03;
        synchronized (abstractC1657Z0) {
            try {
                c0530i03 = abstractC1657Z0.listeners;
                if (c0530i03 != c0530i0) {
                    return false;
                }
                abstractC1657Z0.listeners = c0530i02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: b */
    public final boolean mo415b(AbstractC1657Z0 abstractC1657Z0, Object obj, Object obj2) {
        Object obj3;
        synchronized (abstractC1657Z0) {
            try {
                obj3 = abstractC1657Z0.value;
                if (obj3 != obj) {
                    return false;
                }
                abstractC1657Z0.value = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: c */
    public final boolean mo416c(AbstractC1657Z0 abstractC1657Z0, C1526X0 c1526x0, C1526X0 c1526x02) {
        C1526X0 c1526x03;
        synchronized (abstractC1657Z0) {
            try {
                c1526x03 = abstractC1657Z0.waiters;
                if (c1526x03 != c1526x0) {
                    return false;
                }
                abstractC1657Z0.waiters = c1526x02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: d */
    public final C0530I0 mo417d(AbstractC1657Z0 abstractC1657Z0) {
        C0530I0 c0530i0;
        C0530I0 c0530i02 = C0530I0.f6141d;
        synchronized (abstractC1657Z0) {
            try {
                c0530i0 = abstractC1657Z0.listeners;
                if (c0530i0 != c0530i02) {
                    abstractC1657Z0.listeners = c0530i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0530i0;
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: e */
    public final C1526X0 mo418e(AbstractC1657Z0 abstractC1657Z0) {
        C1526X0 c1526x0;
        C1526X0 c1526x02 = C1526X0.f17354c;
        synchronized (abstractC1657Z0) {
            try {
                c1526x0 = abstractC1657Z0.waiters;
                if (c1526x0 != c1526x02) {
                    abstractC1657Z0.waiters = c1526x02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1526x0;
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: f */
    public final void mo419f(C1526X0 c1526x0, C1526X0 c1526x02) {
        c1526x0.f17356b = c1526x02;
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: g */
    public final void mo420g(C1526X0 c1526x0, Thread thread) {
        c1526x0.f17355a = thread;
    }
}
