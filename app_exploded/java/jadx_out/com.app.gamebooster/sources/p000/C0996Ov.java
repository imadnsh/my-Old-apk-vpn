package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: Ov */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0996Ov extends AbstractC10446cP1 {

    /* renamed from: e */
    public final C7496jr f11254e;

    /* renamed from: f */
    public final /* synthetic */ AtomicReferenceArray f11255f;

    public C0996Ov(long j, C0996Ov c0996Ov, C7496jr c7496jr, int i) {
        super(j, c0996Ov, i);
        this.f11254e = c7496jr;
        this.f11255f = new AtomicReferenceArray(AbstractC7635lr.f51876b * 2);
    }

    @Override // p000.AbstractC10446cP1
    /* renamed from: g */
    public final int mo5435g() {
        return AbstractC7635lr.f51876b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0059, code lost:
    
        m5440n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x005c, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005e, code lost:
    
        p000.AbstractC10379bz0.m10862n(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // p000.AbstractC10446cP1
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo5436h(int r5, p000.InterfaceC0481HG r6) {
        /*
            r4 = this;
            int r6 = p000.AbstractC7635lr.f51876b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            int r6 = r5 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r4.f11255f
            r1.get(r6)
        L11:
            java.lang.Object r6 = r4.m5438l(r5)
            boolean r1 = r6 instanceof p000.Rq2
            jr r2 = r4.f11254e
            r3 = 0
            if (r1 != 0) goto L62
            boolean r1 = r6 instanceof p000.Tq2
            if (r1 == 0) goto L21
            goto L62
        L21:
            pV r1 = p000.AbstractC7635lr.f51884j
            if (r6 == r1) goto L59
            pV r1 = p000.AbstractC7635lr.f51885k
            if (r6 != r1) goto L2a
            goto L59
        L2a:
            pV r1 = p000.AbstractC7635lr.f51881g
            if (r6 == r1) goto L11
            pV r1 = p000.AbstractC7635lr.f51880f
            if (r6 != r1) goto L33
            goto L11
        L33:
            pV r5 = p000.AbstractC7635lr.f51883i
            if (r6 == r5) goto L7c
            pV r5 = p000.AbstractC7635lr.f51878d
            if (r6 != r5) goto L3c
            goto L7c
        L3c:
            pV r5 = p000.AbstractC7635lr.f51886l
            if (r6 != r5) goto L41
            goto L7c
        L41:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpected state: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L59:
            r4.m5440n(r5, r3)
            if (r0 == 0) goto L7c
            p000.AbstractC10379bz0.m10862n(r2)
            return
        L62:
            if (r0 == 0) goto L67
            pV r1 = p000.AbstractC7635lr.f51884j
            goto L69
        L67:
            pV r1 = p000.AbstractC7635lr.f51885k
        L69:
            boolean r6 = r4.m5437k(r5, r6, r1)
            if (r6 == 0) goto L11
            r4.m5440n(r5, r3)
            r6 = r0 ^ 1
            r4.m5439m(r5, r6)
            if (r0 == 0) goto L7c
            p000.AbstractC10379bz0.m10862n(r2)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0996Ov.mo5436h(int, HG):void");
    }

    /* renamed from: k */
    public final boolean m5437k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.f11255f;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    /* renamed from: l */
    public final Object m5438l(int i) {
        return this.f11255f.get((i * 2) + 1);
    }

    /* renamed from: m */
    public final void m5439m(int i, boolean z) {
        if (z) {
            C7496jr c7496jr = this.f11254e;
            AbstractC10379bz0.m10862n(c7496jr);
            c7496jr.m31796K((this.f22495c * AbstractC7635lr.f51876b) + i);
        }
        m11037i();
    }

    /* renamed from: n */
    public final void m5440n(int i, Object obj) {
        this.f11255f.set(i * 2, obj);
    }

    /* renamed from: o */
    public final void m5441o(int i, Object obj) {
        this.f11255f.set((i * 2) + 1, obj);
    }
}
