package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: kv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11837kv2 {

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f51247b = AtomicReferenceFieldUpdater.newUpdater(C11837kv2.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f51248c = AtomicIntegerFieldUpdater.newUpdater(C11837kv2.class, "producerIndex$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f51249d = AtomicIntegerFieldUpdater.newUpdater(C11837kv2.class, "consumerIndex$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f51250e = AtomicIntegerFieldUpdater.newUpdater(C11837kv2.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a */
    public final AtomicReferenceArray f51251a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* renamed from: a */
    public final AbstractRunnableC13014s62 m32091a(AbstractRunnableC13014s62 abstractRunnableC13014s62) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f51248c;
        if (atomicIntegerFieldUpdater.get(this) - f51249d.get(this) == 127) {
            return abstractRunnableC13014s62;
        }
        if (abstractRunnableC13014s62.f56702b) {
            f51250e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f51251a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, abstractRunnableC13014s62);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* renamed from: b */
    public final AbstractRunnableC13014s62 m32092b() {
        AbstractRunnableC13014s62 abstractRunnableC13014s62;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f51249d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - f51248c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (abstractRunnableC13014s62 = (AbstractRunnableC13014s62) this.f51251a.getAndSet(i2, null)) != null) {
                if (abstractRunnableC13014s62.f56702b) {
                    f51250e.decrementAndGet(this);
                }
                return abstractRunnableC13014s62;
            }
        }
    }

    /* renamed from: c */
    public final AbstractRunnableC13014s62 m32093c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.f51251a;
        AbstractRunnableC13014s62 abstractRunnableC13014s62 = (AbstractRunnableC13014s62) atomicReferenceArray.get(i2);
        if (abstractRunnableC13014s62 != null && abstractRunnableC13014s62.f56702b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, abstractRunnableC13014s62, null)) {
                if (atomicReferenceArray.get(i2) != abstractRunnableC13014s62) {
                }
            }
            if (z) {
                f51250e.decrementAndGet(this);
            }
            return abstractRunnableC13014s62;
        }
        return null;
    }
}
