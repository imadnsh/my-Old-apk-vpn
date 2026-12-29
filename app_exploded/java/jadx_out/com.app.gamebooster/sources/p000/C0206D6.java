package p000;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: D6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0206D6 extends AbstractC11621je0 {

    /* renamed from: i */
    public final AtomicReferenceFieldUpdater f2428i;

    /* renamed from: j */
    public final AtomicIntegerFieldUpdater f2429j;

    public C0206D6(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f2428i = atomicReferenceFieldUpdater;
        this.f2429j = atomicIntegerFieldUpdater;
    }

    @Override // p000.AbstractC11621je0
    /* renamed from: o */
    public final void mo1464o(C8351wA c8351wA, Set set) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f2428i;
            if (atomicReferenceFieldUpdater.compareAndSet(c8351wA, null, set)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(c8351wA) == null);
    }

    @Override // p000.AbstractC11621je0
    /* renamed from: r */
    public final int mo1465r(C8351wA c8351wA) {
        return this.f2429j.decrementAndGet(c8351wA);
    }
}
