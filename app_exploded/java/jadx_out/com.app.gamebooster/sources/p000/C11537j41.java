package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: j41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11537j41 extends C10612dQ1 implements Mutex {

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f49756h = AtomicReferenceFieldUpdater.newUpdater(C11537j41.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public C11537j41() {
        super(1);
        this.owner$volatile = QF0.f12351c;
    }

    /* renamed from: d */
    public final boolean m31418d() {
        return Math.max(C10612dQ1.f43366g.get(this), 0) == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        r2 = r0.f46865b;
        p000.C11537j41.f49756h.set(r2, null);
        r0.f46864a.mo30168f(r1, new p000.C11599jV0(3, r2, r0));
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m31419e(p000.InterfaceC8489yF r7) {
        /*
            r6 = this;
            boolean r0 = r6.m31420f()
            Ti2 r1 = p000.Ti2.f14964a
            if (r0 == 0) goto L9
            goto L49
        L9:
            yF r7 = p000.AbstractC10369bv2.m10803y(r7)
            nu r7 = p000.AbstractC0677K8.m4016K(r7)
            i41 r0 = new i41     // Catch: java.lang.Throwable -> L4a
            r0.<init>(r6, r7)     // Catch: java.lang.Throwable -> L4a
        L16:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = p000.C10612dQ1.f43366g     // Catch: java.lang.Throwable -> L4a
            int r2 = r2.getAndDecrement(r6)     // Catch: java.lang.Throwable -> L4a
            int r3 = r6.f43367a     // Catch: java.lang.Throwable -> L4a
            if (r2 > r3) goto L16
            if (r2 <= 0) goto L36
            j41 r2 = r0.f46865b     // Catch: java.lang.Throwable -> L4a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = p000.C11537j41.f49756h     // Catch: java.lang.Throwable -> L4a
            r4 = 0
            r3.set(r2, r4)     // Catch: java.lang.Throwable -> L4a
            nu r3 = r0.f46864a     // Catch: java.lang.Throwable -> L4a
            jV0 r4 = new jV0     // Catch: java.lang.Throwable -> L4a
            r5 = 3
            r4.<init>(r5, r2, r0)     // Catch: java.lang.Throwable -> L4a
            r3.mo30168f(r1, r4)     // Catch: java.lang.Throwable -> L4a
            goto L3c
        L36:
            boolean r2 = r6.m28820b(r0)     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L16
        L3c:
            java.lang.Object r7 = r7.m32862s()
            TG r0 = p000.EnumC1281TG.f14601a
            if (r7 != r0) goto L45
            goto L46
        L45:
            r7 = r1
        L46:
            if (r7 != r0) goto L49
            return r7
        L49:
            return r1
        L4a:
            r0 = move-exception
            r7.m32853A()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11537j41.m31419e(yF):java.lang.Object");
    }

    /* renamed from: f */
    public final boolean m31420f() {
        int i;
        char c;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C10612dQ1.f43366g;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.f43367a;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i > i3) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                if (i2 <= 0) {
                    c = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    f49756h.set(this, null);
                    c = 0;
                    break;
                }
            }
        }
        if (c == 0) {
            return true;
        }
        if (c == 1) {
            return false;
        }
        if (c != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
    }

    /* renamed from: g */
    public final void m31421g(Object obj) {
        while (m31418d()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f49756h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C7894pV c7894pV = QF0.f12351c;
            if (obj2 != c7894pV) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c7894pV)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    m28821c();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + AbstractC6490eM.m29044M(this) + "[isLocked=" + m31418d() + ",owner=" + f49756h.get(this) + ']';
    }
}
