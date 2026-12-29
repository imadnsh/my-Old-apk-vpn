package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: V1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1393V1 extends AbstractC1070Q1 {

    /* renamed from: a */
    public final AtomicReferenceFieldUpdater f15946a;

    /* renamed from: b */
    public final AtomicReferenceFieldUpdater f15947b;

    /* renamed from: c */
    public final AtomicReferenceFieldUpdater f15948c;

    /* renamed from: d */
    public final AtomicReferenceFieldUpdater f15949d;

    /* renamed from: e */
    public final AtomicReferenceFieldUpdater f15950e;

    public C1393V1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f15946a = atomicReferenceFieldUpdater;
        this.f15947b = atomicReferenceFieldUpdater2;
        this.f15948c = atomicReferenceFieldUpdater3;
        this.f15949d = atomicReferenceFieldUpdater4;
        this.f15950e = atomicReferenceFieldUpdater5;
    }

    @Override // p000.AbstractC1070Q1
    /* renamed from: a */
    public final boolean mo5845a(AbstractC1658Z1 abstractC1658Z1, C1330U1 c1330u1, C1330U1 c1330u12) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f15949d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1658Z1, c1330u1, c1330u12)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1658Z1) == c1330u1);
        return false;
    }

    @Override // p000.AbstractC1070Q1
    /* renamed from: b */
    public final boolean mo5846b(AbstractC1658Z1 abstractC1658Z1, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f15950e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1658Z1, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1658Z1) == obj);
        return false;
    }

    @Override // p000.AbstractC1070Q1
    /* renamed from: c */
    public final boolean mo5847c(AbstractC1658Z1 abstractC1658Z1, C1591Y1 c1591y1, C1591Y1 c1591y12) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f15948c;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1658Z1, c1591y1, c1591y12)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1658Z1) == c1591y1);
        return false;
    }

    @Override // p000.AbstractC1070Q1
    /* renamed from: d */
    public final void mo5848d(C1591Y1 c1591y1, C1591Y1 c1591y12) {
        this.f15947b.lazySet(c1591y1, c1591y12);
    }

    @Override // p000.AbstractC1070Q1
    /* renamed from: e */
    public final void mo5849e(C1591Y1 c1591y1, Thread thread) {
        this.f15946a.lazySet(c1591y1, thread);
    }
}
