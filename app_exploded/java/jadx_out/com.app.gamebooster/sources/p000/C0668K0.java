package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: K0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0668K0 extends AbstractC0067B0 {

    /* renamed from: a */
    public final AtomicReferenceFieldUpdater f7548a;

    /* renamed from: b */
    public final AtomicReferenceFieldUpdater f7549b;

    /* renamed from: c */
    public final AtomicReferenceFieldUpdater f7550c;

    /* renamed from: d */
    public final AtomicReferenceFieldUpdater f7551d;

    /* renamed from: e */
    public final AtomicReferenceFieldUpdater f7552e;

    public C0668K0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f7548a = atomicReferenceFieldUpdater;
        this.f7549b = atomicReferenceFieldUpdater2;
        this.f7550c = atomicReferenceFieldUpdater3;
        this.f7551d = atomicReferenceFieldUpdater4;
        this.f7552e = atomicReferenceFieldUpdater5;
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: a */
    public final boolean mo414a(AbstractC1657Z0 abstractC1657Z0, C0530I0 c0530i0, C0530I0 c0530i02) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7551d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1657Z0, c0530i0, c0530i02)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1657Z0) == c0530i0);
        return false;
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: b */
    public final boolean mo415b(AbstractC1657Z0 abstractC1657Z0, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7552e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1657Z0, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1657Z0) == obj);
        return false;
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: c */
    public final boolean mo416c(AbstractC1657Z0 abstractC1657Z0, C1526X0 c1526x0, C1526X0 c1526x02) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7550c;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1657Z0, c1526x0, c1526x02)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1657Z0) == c1526x0);
        return false;
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: d */
    public final C0530I0 mo417d(AbstractC1657Z0 abstractC1657Z0) {
        return (C0530I0) this.f7551d.getAndSet(abstractC1657Z0, C0530I0.f6141d);
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: e */
    public final C1526X0 mo418e(AbstractC1657Z0 abstractC1657Z0) {
        return (C1526X0) this.f7550c.getAndSet(abstractC1657Z0, C1526X0.f17354c);
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: f */
    public final void mo419f(C1526X0 c1526x0, C1526X0 c1526x02) {
        this.f7549b.lazySet(c1526x0, c1526x02);
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: g */
    public final void mo420g(C1526X0 c1526x0, Thread thread) {
        this.f7548a.lazySet(c1526x0, thread);
    }
}
