package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: zR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C14200zR0 {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f61832a = AtomicReferenceFieldUpdater.newUpdater(C14200zR0.class, Object.class, "_next$volatile");

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f61833b = AtomicReferenceFieldUpdater.newUpdater(C14200zR0.class, Object.class, "_prev$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f61834c = AtomicReferenceFieldUpdater.newUpdater(C14200zR0.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* renamed from: c */
    public final boolean m36311c(C14200zR0 c14200zR0, int i) {
        while (true) {
            C14200zR0 m36312d = m36312d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f61833b;
            if (m36312d == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    m36312d = (C14200zR0) obj;
                    if (!m36312d.mo32596g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(m36312d);
                }
            }
            if (m36312d instanceof ZO0) {
                return (((ZO0) m36312d).f19244d & i) == 0 && m36312d.m36311c(c14200zR0, i);
            }
            atomicReferenceFieldUpdater.set(c14200zR0, m36312d);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f61832a;
            atomicReferenceFieldUpdater2.set(c14200zR0, this);
            while (!atomicReferenceFieldUpdater2.compareAndSet(m36312d, this, c14200zR0)) {
                if (atomicReferenceFieldUpdater2.get(m36312d) != this) {
                    break;
                }
            }
            c14200zR0.m36313e(this);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        r6 = ((p000.NG1) r6).f10048a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r5.get(r4) == r3) goto L43;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C14200zR0 m36312d() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p000.C14200zR0.f61833b
            java.lang.Object r1 = r0.get(r9)
            zR0 r1 = (p000.C14200zR0) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = p000.C14200zR0.f61832a
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            return r3
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            return r3
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.mo32596g()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            boolean r7 = r6 instanceof p000.NG1
            if (r7 == 0) goto L4b
            if (r4 == 0) goto L44
            NG1 r6 = (p000.NG1) r6
            zR0 r6 = r6.f10048a
        L35:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L3d
            r3 = r4
            goto La
        L3d:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L35
            goto L0
        L44:
            java.lang.Object r3 = r0.get(r3)
            zR0 r3 = (p000.C14200zR0) r3
            goto Lb
        L4b:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            p000.AbstractC10379bz0.m10863o(r6, r4)
            r4 = r6
            zR0 r4 = (p000.C14200zR0) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14200zR0.m36312d():zR0");
    }

    /* renamed from: e */
    public final void m36313e(C14200zR0 c14200zR0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f61833b;
            C14200zR0 c14200zR02 = (C14200zR0) atomicReferenceFieldUpdater.get(c14200zR0);
            if (f61832a.get(this) != c14200zR0) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(c14200zR0, c14200zR02, this)) {
                if (atomicReferenceFieldUpdater.get(c14200zR0) != c14200zR02) {
                    break;
                }
            }
            if (mo32596g()) {
                c14200zR0.m36312d();
                return;
            }
            return;
        }
    }

    /* renamed from: f */
    public final C14200zR0 m36314f() {
        C14200zR0 c14200zR0;
        Object obj = f61832a.get(this);
        NG1 ng1 = obj instanceof NG1 ? (NG1) obj : null;
        if (ng1 != null && (c14200zR0 = ng1.f10048a) != null) {
            return c14200zR0;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C14200zR0) obj;
    }

    /* renamed from: g */
    public boolean mo32596g() {
        return f61832a.get(this) instanceof NG1;
    }

    public String toString() {
        return new C12721qK0(1, 3, AbstractC6490eM.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + AbstractC6490eM.m29044M(this);
    }
}
