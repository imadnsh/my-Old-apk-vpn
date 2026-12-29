package p000;

import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Mi2 extends C13215tM1 {

    /* renamed from: e */
    public final ThreadLocal f9572e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Mi2(p000.InterfaceC8489yF r3, p000.InterfaceC0481HG r4) {
        /*
            r2 = this;
            su r0 = p000.C8133su.f57325c
            FG r1 = r4.get(r0)
            if (r1 != 0) goto Ld
            HG r0 = r4.plus(r0)
            goto Le
        Ld:
            r0 = r4
        Le:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f9572e = r0
            HG r3 = r3.get$context()
            V81 r0 = p000.V81.f16064e
            FG r3 = r3.get(r0)
            boolean r3 = r3 instanceof p000.AbstractC0685KG
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Object r3 = p000.AbstractC0492HP.m3118V(r4, r3)
            p000.AbstractC0492HP.m3111O(r4, r3)
            r2.m4767m0(r4, r3)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Mi2.<init>(yF, HG):void");
    }

    @Override // p000.C13215tM1
    /* renamed from: j0 */
    public final void mo4764j0() {
        m4766l0();
    }

    /* renamed from: k0 */
    public final boolean m4765k0() {
        boolean z = this.threadLocalIsSet && this.f9572e.get() == null;
        this.f9572e.remove();
        return !z;
    }

    /* renamed from: l0 */
    public final void m4766l0() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f9572e.get();
            if (pair != null) {
                AbstractC0492HP.m3111O((InterfaceC0481HG) pair.f51157a, pair.f51158b);
            }
            this.f9572e.remove();
        }
    }

    /* renamed from: m0 */
    public final void m4767m0(InterfaceC0481HG interfaceC0481HG, Object obj) {
        this.threadLocalIsSet = true;
        this.f9572e.set(new Pair(interfaceC0481HG, obj));
    }

    @Override // p000.C13215tM1, p000.C12209nB0
    /* renamed from: r */
    public final void mo1892r(Object obj) {
        m4766l0();
        Object m31652M = AbstractC11621je0.m31652M(obj);
        InterfaceC8489yF interfaceC8489yF = this.f57676d;
        InterfaceC0481HG interfaceC0481HG = interfaceC8489yF.get$context();
        Object m3118V = AbstractC0492HP.m3118V(interfaceC0481HG, null);
        Mi2 m4009E0 = m3118V != AbstractC0492HP.f5749i ? AbstractC0677K8.m4009E0(interfaceC8489yF, interfaceC0481HG, m3118V) : null;
        try {
            interfaceC8489yF.resumeWith(m31652M);
            if (m4009E0 == null || m4009E0.m4765k0()) {
                AbstractC0492HP.m3111O(interfaceC0481HG, m3118V);
            }
        } catch (Throwable th) {
            if (m4009E0 == null || m4009E0.m4765k0()) {
                AbstractC0492HP.m3111O(interfaceC0481HG, m3118V);
            }
            throw th;
        }
    }
}
