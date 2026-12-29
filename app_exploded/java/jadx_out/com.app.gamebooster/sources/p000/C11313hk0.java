package p000;

import java.util.List;

/* renamed from: hk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11313hk0 {

    /* renamed from: a */
    public final YI0 f46547a;

    /* renamed from: b */
    public boolean f46548b;

    /* renamed from: c */
    public boolean f46549c;

    /* renamed from: d */
    public boolean f46550d;

    /* renamed from: e */
    public boolean f46551e;

    /* renamed from: f */
    public final E31 f46552f = new E31();

    /* renamed from: g */
    public final C12696q91 f46553g = new C12696q91();

    /* renamed from: h */
    public final C13656w31 f46554h = new C13656w31(10);

    public C11313hk0(YI0 yi0) {
        this.f46547a = yi0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* renamed from: a */
    public final void m30118a(long j, List list, boolean z) {
        C13656w31 c13656w31;
        int i;
        C10410c91 c10410c91;
        C10410c91 c10410c912;
        int size = list.size();
        C12696q91 c12696q91 = this.f46553g;
        C12696q91 c12696q912 = c12696q91;
        boolean z2 = true;
        int i2 = 0;
        while (true) {
            c13656w31 = this.f46554h;
            if (i2 >= size) {
                break;
            }
            AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) list.get(i2);
            if (abstractC11039g11.isAttached()) {
                abstractC11039g11.setDetachedListener$ui(new C6539f3(9, this, abstractC11039g11));
                if (z2) {
                    X31 x31 = c12696q912.f55365a;
                    ?? r14 = x31.f17378a;
                    int i3 = x31.f17380c;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            c10410c912 = 0;
                            break;
                        }
                        c10410c912 = r14[i4];
                        if (AbstractC10379bz0.m10859k(((C10410c91) c10410c912).f22290c, abstractC11039g11)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    c10410c91 = c10410c912;
                    if (c10410c91 != null) {
                        c10410c91.f22296i = true;
                        c10410c91.f22291d.m28899b(j);
                        if (z) {
                            Object m35311d = c13656w31.m35311d(j);
                            if (m35311d == null) {
                                m35311d = new E31();
                                c13656w31.m35314g(j, m35311d);
                            }
                            ((E31) m35311d).m1768a(c10410c91);
                        }
                        c12696q912 = c10410c91;
                    } else {
                        z2 = false;
                    }
                }
                c10410c91 = new C10410c91(abstractC11039g11);
                c10410c91.f22291d.m28899b(j);
                if (z) {
                    Object m35311d2 = c13656w31.m35311d(j);
                    if (m35311d2 == null) {
                        m35311d2 = new E31();
                        c13656w31.m35314g(j, m35311d2);
                    }
                    ((E31) m35311d2).m1768a(c10410c91);
                }
                c12696q912.f55365a.m8107b(c10410c91);
                c12696q912 = c10410c91;
            }
            i2++;
        }
        if (z) {
            long[] jArr = c13656w31.f59497b;
            Object[] objArr = c13656w31.f59498c;
            long[] jArr2 = c13656w31.f59496a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j2 = jArr2[i5];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((255 & j2) < 128) {
                                int i9 = (i5 << 3) + i8;
                                long j3 = jArr[i9];
                                E31 e31 = (E31) objArr[i9];
                                i = i6;
                                X31 x312 = c12696q91.f55365a;
                                Object[] objArr2 = x312.f17378a;
                                int i10 = x312.f17380c;
                                for (int i11 = 0; i11 < i10; i11++) {
                                    ((C10410c91) objArr2[i11]).m11001f(j3, e31);
                                }
                            } else {
                                i = i6;
                            }
                            j2 >>= i;
                            i8++;
                            i6 = i;
                        }
                        if (i7 != i6) {
                            break;
                        }
                    }
                    if (i5 == length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        c13656w31.m35308a();
    }

    /* renamed from: b */
    public final boolean m30119b(C11437iV1 c11437iV1, boolean z) {
        ST0 st0 = (ST0) c11437iV1.f47148c;
        YI0 yi0 = this.f46547a;
        C12696q91 c12696q91 = this.f46553g;
        boolean mo10996a = c12696q91.mo10996a(st0, yi0, c11437iV1, z);
        X31 x31 = c12696q91.f55365a;
        if (!mo10996a) {
            return false;
        }
        boolean z2 = true;
        this.f46548b = true;
        Object[] objArr = x31.f17378a;
        int i = x31.f17380c;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((C10410c91) objArr[i2]).m11000e(c11437iV1, z) || z3;
        }
        Object[] objArr2 = x31.f17378a;
        int i3 = x31.f17380c;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((C10410c91) objArr2[i4]).m10999d(c11437iV1) || z4;
        }
        c12696q91.mo10997b(c11437iV1);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.f46548b = false;
        if (this.f46551e) {
            this.f46551e = false;
            E31 e31 = this.f46552f;
            int i5 = e31.f3112b;
            for (int i6 = 0; i6 < i5; i6++) {
                m30121d((AbstractC11039g11) e31.m1773f(i6));
            }
            e31.m1771d();
        }
        if (this.f46549c) {
            this.f46549c = false;
            m30120c();
        }
        if (this.f46550d) {
            this.f46550d = false;
            c12696q91.f55365a.m8112h();
        }
        return z2;
    }

    /* renamed from: c */
    public final void m30120c() {
        if (this.f46548b) {
            this.f46549c = true;
            return;
        }
        C12696q91 c12696q91 = this.f46553g;
        X31 x31 = c12696q91.f55365a;
        Object[] objArr = x31.f17378a;
        int i = x31.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            ((C10410c91) objArr[i2]).m10998c();
        }
        if (this.f46550d) {
            this.f46550d = true;
        } else {
            c12696q91.f55365a.m8112h();
        }
    }

    /* renamed from: d */
    public final void m30121d(AbstractC11039g11 abstractC11039g11) {
        if (this.f46548b) {
            this.f46551e = true;
            this.f46552f.m1768a(abstractC11039g11);
            return;
        }
        C12696q91 c12696q91 = this.f46553g;
        E31 e31 = c12696q91.f55366b;
        e31.m1771d();
        e31.m1768a(c12696q91);
        while (e31.m1776i()) {
            C12696q91 c12696q912 = (C12696q91) e31.m1778k(e31.f3112b - 1);
            int i = 0;
            while (true) {
                X31 x31 = c12696q912.f55365a;
                if (i < x31.f17380c) {
                    C10410c91 c10410c91 = (C10410c91) x31.f17378a[i];
                    if (AbstractC10379bz0.m10859k(c10410c91.f22290c, abstractC11039g11)) {
                        c12696q912.f55365a.m8115k(c10410c91);
                        c10410c91.m10998c();
                    } else {
                        e31.m1768a(c10410c91);
                        i++;
                    }
                }
            }
        }
    }
}
