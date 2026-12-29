package p000;

/* renamed from: yV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14047yV1 extends AbstractC11039g11 implements InterfaceC12227nJ0 {

    /* renamed from: a */
    public float f61217a;

    /* renamed from: b */
    public float f61218b;

    /* renamed from: c */
    public float f61219c;

    /* renamed from: d */
    public float f61220d;

    /* renamed from: e */
    public boolean f61221e;

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        long m36110r0 = m36110r0((InterfaceC12584pX0) interfaceC9728Ty0);
        if (C7945qE.m33510e(m36110r0)) {
            return C7945qE.m33512g(m36110r0);
        }
        if (!this.f61221e) {
            i = AbstractC8158tE.m34617g(i, m36110r0);
        }
        return AbstractC8158tE.m34616f(interfaceC9674Sy0.mo937c(i), m36110r0);
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        long m36110r0 = m36110r0((InterfaceC12584pX0) interfaceC9728Ty0);
        if (C7945qE.m33511f(m36110r0)) {
            return C7945qE.m33513h(m36110r0);
        }
        if (!this.f61221e) {
            i = AbstractC8158tE.m34616f(i, m36110r0);
        }
        return AbstractC8158tE.m34617g(interfaceC9674Sy0.mo935N(i), m36110r0);
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        int m33515j;
        int m33513h;
        int m33514i;
        int m33512g;
        long m34611a;
        long m36110r0 = m36110r0(interfaceC12584pX0);
        if (this.f61221e) {
            m34611a = AbstractC8158tE.m34615e(j, m36110r0);
        } else {
            if (Float.isNaN(this.f61217a)) {
                m33515j = C7945qE.m33515j(j);
                int m33513h2 = C7945qE.m33513h(m36110r0);
                if (m33515j > m33513h2) {
                    m33515j = m33513h2;
                }
            } else {
                m33515j = C7945qE.m33515j(m36110r0);
            }
            if (Float.isNaN(this.f61219c)) {
                m33513h = C7945qE.m33513h(j);
                int m33515j2 = C7945qE.m33515j(m36110r0);
                if (m33513h < m33515j2) {
                    m33513h = m33515j2;
                }
            } else {
                m33513h = C7945qE.m33513h(m36110r0);
            }
            if (Float.isNaN(this.f61218b)) {
                m33514i = C7945qE.m33514i(j);
                int m33512g2 = C7945qE.m33512g(m36110r0);
                if (m33514i > m33512g2) {
                    m33514i = m33512g2;
                }
            } else {
                m33514i = C7945qE.m33514i(m36110r0);
            }
            if (Float.isNaN(this.f61220d)) {
                m33512g = C7945qE.m33512g(j);
                int m33514i2 = C7945qE.m33514i(m36110r0);
                if (m33512g < m33514i2) {
                    m33512g = m33514i2;
                }
            } else {
                m33512g = C7945qE.m33512g(m36110r0);
            }
            m34611a = AbstractC8158tE.m34611a(m33515j, m33513h, m33514i, m33512g);
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(m34611a);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C8254ui(mo936P, 5));
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        long m36110r0 = m36110r0((InterfaceC12584pX0) interfaceC9728Ty0);
        if (C7945qE.m33510e(m36110r0)) {
            return C7945qE.m33512g(m36110r0);
        }
        if (!this.f61221e) {
            i = AbstractC8158tE.m34617g(i, m36110r0);
        }
        return AbstractC8158tE.m34616f(interfaceC9674Sy0.mo932E(i), m36110r0);
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        long m36110r0 = m36110r0((InterfaceC12584pX0) interfaceC9728Ty0);
        if (C7945qE.m33511f(m36110r0)) {
            return C7945qE.m33513h(m36110r0);
        }
        if (!this.f61221e) {
            i = AbstractC8158tE.m34616f(i, m36110r0);
        }
        return AbstractC8158tE.m34617g(interfaceC9674Sy0.mo934L(i), m36110r0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (r4 != Integer.MAX_VALUE) goto L24;
     */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m36110r0(p000.InterfaceC12584pX0 r7) {
        /*
            r6 = this;
            float r0 = r6.f61219c
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L16
            float r0 = r6.f61219c
            int r0 = r7.mo1649G(r0)
            if (r0 >= 0) goto L17
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            float r3 = r6.f61220d
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L29
            float r3 = r6.f61220d
            int r3 = r7.mo1649G(r3)
            if (r3 >= 0) goto L2a
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            float r4 = r6.f61217a
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L41
            float r4 = r6.f61217a
            int r4 = r7.mo1649G(r4)
            if (r4 >= 0) goto L3b
            r4 = r2
        L3b:
            if (r4 <= r0) goto L3e
            r4 = r0
        L3e:
            if (r4 == r1) goto L41
            goto L42
        L41:
            r4 = r2
        L42:
            float r5 = r6.f61218b
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L59
            float r5 = r6.f61218b
            int r7 = r7.mo1649G(r5)
            if (r7 >= 0) goto L53
            r7 = r2
        L53:
            if (r7 <= r3) goto L56
            r7 = r3
        L56:
            if (r7 == r1) goto L59
            r2 = r7
        L59:
            long r0 = p000.AbstractC8158tE.m34611a(r4, r0, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14047yV1.m36110r0(pX0):long");
    }
}
