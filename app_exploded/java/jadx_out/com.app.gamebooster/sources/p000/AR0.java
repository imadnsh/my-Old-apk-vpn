package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AR0 {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f219a = AtomicReferenceFieldUpdater.newUpdater(AR0.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new CR0(8, false);

    /* renamed from: a */
    public final boolean m172a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f219a;
            CR0 cr0 = (CR0) atomicReferenceFieldUpdater.get(this);
            int m1182a = cr0.m1182a(runnable);
            if (m1182a == 0) {
                return true;
            }
            if (m1182a == 1) {
                CR0 m1184c = cr0.m1184c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, cr0, m1184c) && atomicReferenceFieldUpdater.get(this) == cr0) {
                }
            } else if (m1182a == 2) {
                return false;
            }
        }
    }

    /* renamed from: b */
    public final void m173b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f219a;
            CR0 cr0 = (CR0) atomicReferenceFieldUpdater.get(this);
            if (cr0.m1183b()) {
                return;
            }
            CR0 m1184c = cr0.m1184c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, cr0, m1184c) && atomicReferenceFieldUpdater.get(this) == cr0) {
            }
        }
    }

    /* renamed from: c */
    public final int m174c() {
        CR0 cr0 = (CR0) f219a.get(this);
        cr0.getClass();
        long j = CR0.f1891f.get(cr0);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    /* renamed from: d */
    public final Object m175d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f219a;
            CR0 cr0 = (CR0) atomicReferenceFieldUpdater.get(this);
            Object m1185d = cr0.m1185d();
            if (m1185d != CR0.f1892g) {
                return m1185d;
            }
            CR0 m1184c = cr0.m1184c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, cr0, m1184c) && atomicReferenceFieldUpdater.get(this) == cr0) {
            }
        }
    }
}
