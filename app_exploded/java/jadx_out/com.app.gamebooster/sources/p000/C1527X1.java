package p000;

/* renamed from: X1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1527X1 extends AbstractC1070Q1 {
    @Override // p000.AbstractC1070Q1
    /* renamed from: a */
    public final boolean mo5845a(AbstractC1658Z1 abstractC1658Z1, C1330U1 c1330u1, C1330U1 c1330u12) {
        synchronized (abstractC1658Z1) {
            try {
                if (abstractC1658Z1.listeners != c1330u1) {
                    return false;
                }
                abstractC1658Z1.listeners = c1330u12;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC1070Q1
    /* renamed from: b */
    public final boolean mo5846b(AbstractC1658Z1 abstractC1658Z1, Object obj, Object obj2) {
        synchronized (abstractC1658Z1) {
            try {
                if (abstractC1658Z1.value != obj) {
                    return false;
                }
                abstractC1658Z1.value = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC1070Q1
    /* renamed from: c */
    public final boolean mo5847c(AbstractC1658Z1 abstractC1658Z1, C1591Y1 c1591y1, C1591Y1 c1591y12) {
        synchronized (abstractC1658Z1) {
            try {
                if (abstractC1658Z1.waiters != c1591y1) {
                    return false;
                }
                abstractC1658Z1.waiters = c1591y12;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC1070Q1
    /* renamed from: d */
    public final void mo5848d(C1591Y1 c1591y1, C1591Y1 c1591y12) {
        c1591y1.f18199b = c1591y12;
    }

    @Override // p000.AbstractC1070Q1
    /* renamed from: e */
    public final void mo5849e(C1591Y1 c1591y1, Thread thread) {
        c1591y1.f18198a = thread;
    }
}
