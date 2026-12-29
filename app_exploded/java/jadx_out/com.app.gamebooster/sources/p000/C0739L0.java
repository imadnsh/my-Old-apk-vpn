package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: L0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0739L0 extends H02 {

    /* renamed from: f */
    public final AtomicReferenceFieldUpdater f8370f;

    /* renamed from: g */
    public final AtomicReferenceFieldUpdater f8371g;

    /* renamed from: h */
    public final AtomicReferenceFieldUpdater f8372h;

    /* renamed from: i */
    public final AtomicReferenceFieldUpdater f8373i;

    /* renamed from: j */
    public final AtomicReferenceFieldUpdater f8374j;

    public C0739L0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f8370f = atomicReferenceFieldUpdater;
        this.f8371g = atomicReferenceFieldUpdater2;
        this.f8372h = atomicReferenceFieldUpdater3;
        this.f8373i = atomicReferenceFieldUpdater4;
        this.f8374j = atomicReferenceFieldUpdater5;
    }

    @Override // p000.H02
    /* renamed from: O */
    public final void mo2952O(C1590Y0 c1590y0, C1590Y0 c1590y02) {
        this.f8371g.lazySet(c1590y0, c1590y02);
    }

    @Override // p000.H02
    /* renamed from: P */
    public final void mo2953P(C1590Y0 c1590y0, Thread thread) {
        this.f8370f.lazySet(c1590y0, thread);
    }

    @Override // p000.H02
    /* renamed from: k */
    public final boolean mo2954k(AbstractC1724a1 abstractC1724a1, C0593J0 c0593j0, C0593J0 c0593j02) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f8373i;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1724a1, c0593j0, c0593j02)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1724a1) == c0593j0);
        return false;
    }

    @Override // p000.H02
    /* renamed from: l */
    public final boolean mo2955l(AbstractC1724a1 abstractC1724a1, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f8374j;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1724a1, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1724a1) == obj);
        return false;
    }

    @Override // p000.H02
    /* renamed from: m */
    public final boolean mo2956m(AbstractC1724a1 abstractC1724a1, C1590Y0 c1590y0, C1590Y0 c1590y02) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f8372h;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1724a1, c1590y0, c1590y02)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1724a1) == c1590y0);
        return false;
    }
}
