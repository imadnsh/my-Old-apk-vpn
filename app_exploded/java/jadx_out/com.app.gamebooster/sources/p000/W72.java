package p000;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W72 {

    /* renamed from: a */
    public final C8380wd f16737a;

    /* renamed from: b */
    public final long f16738b;

    /* renamed from: c */
    public final C10738e92 f16739c;

    /* renamed from: d */
    public final InterfaceC13578vd1 f16740d;

    /* renamed from: e */
    public final C12697q92 f16741e;

    /* renamed from: f */
    public long f16742f;

    /* renamed from: g */
    public final C8380wd f16743g;

    /* renamed from: h */
    public final B82 f16744h;

    /* renamed from: i */
    public final C10901f92 f16745i;

    public W72(B82 b82, InterfaceC13578vd1 interfaceC13578vd1, C10901f92 c10901f92, C12697q92 c12697q92) {
        C8380wd c8380wd = b82.f882a;
        long j = b82.f883b;
        C10738e92 c10738e92 = c10901f92 != null ? c10901f92.f44681a : null;
        this.f16737a = c8380wd;
        this.f16738b = j;
        this.f16739c = c10738e92;
        this.f16740d = interfaceC13578vd1;
        this.f16741e = c12697q92;
        this.f16742f = j;
        this.f16743g = c8380wd;
        this.f16744h = b82;
        this.f16745i = c10901f92;
    }

    /* renamed from: a */
    public final List m7835a(Function1 function1) {
        if (!C13512v92.m35088c(this.f16742f)) {
            return Uv2.m7484S(new C0078BA("", 0), new C10779eS1(C13512v92.m35091f(this.f16742f), C13512v92.m35091f(this.f16742f)));
        }
        InterfaceC6572fZ interfaceC6572fZ = (InterfaceC6572fZ) function1.invoke(this);
        if (interfaceC6572fZ != null) {
            return Uv2.m7483R(interfaceC6572fZ);
        }
        return null;
    }

    /* renamed from: b */
    public final Integer m7836b() {
        C10738e92 c10738e92 = this.f16739c;
        if (c10738e92 == null) {
            return null;
        }
        S21 s21 = c10738e92.f43866b;
        int m35090e = C13512v92.m35090e(this.f16742f);
        InterfaceC13578vd1 interfaceC13578vd1 = this.f16740d;
        return Integer.valueOf(interfaceC13578vd1.mo237A(s21.m6608c(s21.m6609d(interfaceC13578vd1.mo238N(m35090e)), true)));
    }

    /* renamed from: c */
    public final Integer m7837c() {
        C10738e92 c10738e92 = this.f16739c;
        if (c10738e92 == null) {
            return null;
        }
        int m35091f = C13512v92.m35091f(this.f16742f);
        InterfaceC13578vd1 interfaceC13578vd1 = this.f16740d;
        return Integer.valueOf(interfaceC13578vd1.mo237A(c10738e92.m29016g(c10738e92.f43866b.m6609d(interfaceC13578vd1.mo238N(m35091f)))));
    }

    /* renamed from: d */
    public final Integer m7838d() {
        int length;
        C10738e92 c10738e92 = this.f16739c;
        if (c10738e92 == null) {
            return null;
        }
        int m7852r = m7852r();
        while (true) {
            C8380wd c8380wd = this.f16737a;
            if (m7852r < c8380wd.f59823b.length()) {
                int length2 = this.f16743g.f59823b.length() - 1;
                if (m7852r <= length2) {
                    length2 = m7852r;
                }
                long m29019j = c10738e92.m29019j(length2);
                int i = C13512v92.f58876c;
                int i2 = (int) (m29019j & 4294967295L);
                if (i2 > m7852r) {
                    length = this.f16740d.mo237A(i2);
                    break;
                }
                m7852r++;
            } else {
                length = c8380wd.f59823b.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    /* renamed from: e */
    public final Integer m7839e() {
        int i;
        C10738e92 c10738e92 = this.f16739c;
        if (c10738e92 == null) {
            return null;
        }
        int m7852r = m7852r();
        while (true) {
            if (m7852r <= 0) {
                i = 0;
                break;
            }
            int length = this.f16743g.f59823b.length() - 1;
            if (m7852r <= length) {
                length = m7852r;
            }
            long m29019j = c10738e92.m29019j(length);
            int i2 = C13512v92.f58876c;
            int i3 = (int) (m29019j >> 32);
            if (i3 < m7852r) {
                i = this.f16740d.mo237A(i3);
                break;
            }
            m7852r--;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: f */
    public final boolean m7840f() {
        C10738e92 c10738e92 = this.f16739c;
        return (c10738e92 != null ? c10738e92.m29017h(m7852r()) : null) != IH1.f6271b;
    }

    /* renamed from: g */
    public final int m7841g(C10738e92 c10738e92, int i) {
        int m7852r = m7852r();
        C12697q92 c12697q92 = this.f16741e;
        if (c12697q92.f55367a == null) {
            c12697q92.f55367a = Float.valueOf(c10738e92.m29012c(m7852r).f47005a);
        }
        S21 s21 = c10738e92.f43866b;
        int m6609d = s21.m6609d(m7852r) + i;
        if (m6609d < 0) {
            return 0;
        }
        if (m6609d >= s21.f13602f) {
            return this.f16743g.f59823b.length();
        }
        float m6607b = s21.m6607b(m6609d) - 1;
        Float f = c12697q92.f55367a;
        AbstractC10379bz0.m10862n(f);
        float floatValue = f.floatValue();
        if ((m7840f() && floatValue >= c10738e92.m29015f(m6609d)) || (!m7840f() && floatValue <= c10738e92.m29014e(m6609d))) {
            return s21.m6608c(m6609d, true);
        }
        return this.f16740d.mo237A(s21.m6612g((Float.floatToRawIntBits(m6607b) & 4294967295L) | (Float.floatToRawIntBits(f.floatValue()) << 32)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r9 == null) goto L9;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m7842h(p000.C10901f92 r9, int r10) {
        /*
            r8 = this;
            YI0 r0 = r9.f44682b
            e92 r1 = r9.f44681a
            if (r0 == 0) goto L13
            YI0 r9 = r9.f44683c
            if (r9 == 0) goto L10
            r2 = 1
            iE1 r9 = r9.mo8546C(r0, r2)
            goto L11
        L10:
            r9 = 0
        L11:
            if (r9 != 0) goto L15
        L13:
            iE1 r9 = p000.C11403iE1.f47004e
        L15:
            B82 r0 = r8.f16744h
            long r2 = r0.f883b
            int r0 = p000.C13512v92.f58876c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r0 = (int) r2
            vd1 r2 = r8.f16740d
            int r0 = r2.mo238N(r0)
            iE1 r0 = r1.m29012c(r0)
            float r3 = r0.f47005a
            float r0 = r0.f47006b
            long r6 = r9.m30268c()
            long r6 = r6 & r4
            int r9 = (int) r6
            float r9 = java.lang.Float.intBitsToFloat(r9)
            float r10 = (float) r10
            float r9 = r9 * r10
            float r9 = r9 + r0
            int r10 = java.lang.Float.floatToRawIntBits(r3)
            long r6 = (long) r10
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r9 = (long) r9
            r0 = 32
            long r6 = r6 << r0
            long r9 = r9 & r4
            long r9 = r9 | r6
            S21 r0 = r1.f43866b
            int r9 = r0.m6612g(r9)
            int r9 = r2.mo237A(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.W72.m7842h(f92, int):int");
    }

    /* renamed from: i */
    public final void m7843i() {
        C12697q92 c12697q92 = this.f16741e;
        c12697q92.f55367a = null;
        C8380wd c8380wd = this.f16743g;
        if (c8380wd.f59823b.length() > 0) {
            if (m7840f()) {
                m7845k();
                return;
            }
            c12697q92.f55367a = null;
            if (c8380wd.f59823b.length() > 0) {
                String str = c8380wd.f59823b;
                long j = this.f16742f;
                int i = C13512v92.f58876c;
                int m33616J = AbstractC12776qh2.m33616J((int) (j & 4294967295L), str);
                if (m33616J != -1) {
                    m7851q(m33616J, m33616J);
                }
            }
        }
    }

    /* renamed from: j */
    public final void m7844j() {
        this.f16741e.f55367a = null;
        C8380wd c8380wd = this.f16743g;
        String str = c8380wd.f59823b;
        String str2 = c8380wd.f59823b;
        if (str.length() > 0) {
            int m1297L = Cg2.m1297L(C13512v92.m35090e(this.f16742f), str2);
            if (m1297L == C13512v92.m35090e(this.f16742f) && m1297L != str2.length()) {
                m1297L = Cg2.m1297L(m1297L + 1, str2);
            }
            m7851q(m1297L, m1297L);
        }
    }

    /* renamed from: k */
    public final void m7845k() {
        this.f16741e.f55367a = null;
        C8380wd c8380wd = this.f16743g;
        if (c8380wd.f59823b.length() > 0) {
            String str = c8380wd.f59823b;
            long j = this.f16742f;
            int i = C13512v92.f58876c;
            int m33622P = AbstractC12776qh2.m33622P((int) (j & 4294967295L), str);
            if (m33622P != -1) {
                m7851q(m33622P, m33622P);
            }
        }
    }

    /* renamed from: l */
    public final void m7846l() {
        this.f16741e.f55367a = null;
        C8380wd c8380wd = this.f16743g;
        String str = c8380wd.f59823b;
        String str2 = c8380wd.f59823b;
        if (str.length() > 0) {
            int m1298M = Cg2.m1298M(C13512v92.m35091f(this.f16742f), str2);
            if (m1298M == C13512v92.m35091f(this.f16742f) && m1298M != 0) {
                m1298M = Cg2.m1298M(m1298M - 1, str2);
            }
            m7851q(m1298M, m1298M);
        }
    }

    /* renamed from: m */
    public final void m7847m() {
        C12697q92 c12697q92 = this.f16741e;
        c12697q92.f55367a = null;
        C8380wd c8380wd = this.f16743g;
        if (c8380wd.f59823b.length() > 0) {
            if (!m7840f()) {
                m7845k();
                return;
            }
            c12697q92.f55367a = null;
            if (c8380wd.f59823b.length() > 0) {
                String str = c8380wd.f59823b;
                long j = this.f16742f;
                int i = C13512v92.f58876c;
                int m33616J = AbstractC12776qh2.m33616J((int) (j & 4294967295L), str);
                if (m33616J != -1) {
                    m7851q(m33616J, m33616J);
                }
            }
        }
    }

    /* renamed from: n */
    public final void m7848n() {
        Integer m7836b;
        this.f16741e.f55367a = null;
        if (this.f16743g.f59823b.length() <= 0 || (m7836b = m7836b()) == null) {
            return;
        }
        int intValue = m7836b.intValue();
        m7851q(intValue, intValue);
    }

    /* renamed from: o */
    public final void m7849o() {
        Integer m7837c;
        this.f16741e.f55367a = null;
        if (this.f16743g.f59823b.length() <= 0 || (m7837c = m7837c()) == null) {
            return;
        }
        int intValue = m7837c.intValue();
        m7851q(intValue, intValue);
    }

    /* renamed from: p */
    public final void m7850p() {
        if (this.f16743g.f59823b.length() > 0) {
            int i = C13512v92.f58876c;
            this.f16742f = AbstractC10369bv2.m10785g((int) (this.f16738b >> 32), (int) (this.f16742f & 4294967295L));
        }
    }

    /* renamed from: q */
    public final void m7851q(int i, int i2) {
        this.f16742f = AbstractC10369bv2.m10785g(i, i2);
    }

    /* renamed from: r */
    public final int m7852r() {
        long j = this.f16742f;
        int i = C13512v92.f58876c;
        return this.f16740d.mo238N((int) (j & 4294967295L));
    }
}
