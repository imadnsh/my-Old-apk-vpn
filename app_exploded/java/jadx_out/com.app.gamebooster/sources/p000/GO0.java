package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GO0 {

    /* renamed from: q */
    public static boolean f4930q;

    /* renamed from: d */
    public final C10523cs1 f4934d;

    /* renamed from: m */
    public final C0495HS f4943m;

    /* renamed from: p */
    public C6581fi f4946p;

    /* renamed from: a */
    public int f4931a = 1000;

    /* renamed from: b */
    public boolean f4932b = false;

    /* renamed from: c */
    public int f4933c = 0;

    /* renamed from: e */
    public int f4935e = 32;

    /* renamed from: f */
    public int f4936f = 32;

    /* renamed from: h */
    public boolean f4938h = false;

    /* renamed from: i */
    public boolean[] f4939i = new boolean[32];

    /* renamed from: j */
    public int f4940j = 1;

    /* renamed from: k */
    public int f4941k = 0;

    /* renamed from: l */
    public int f4942l = 32;

    /* renamed from: n */
    public CX1[] f4944n = new CX1[1000];

    /* renamed from: o */
    public int f4945o = 0;

    /* renamed from: g */
    public C6581fi[] f4937g = new C6581fi[32];

    public GO0() {
        m2593s();
        C0495HS c0495hs = new C0495HS();
        c0495hs.f5793a = new C6454dm(16);
        c0495hs.f5794b = new C6454dm(16);
        c0495hs.f5795c = new CX1[32];
        this.f4943m = c0495hs;
        C10523cs1 c10523cs1 = new C10523cs1(c0495hs);
        c10523cs1.f42859f = new CX1[128];
        c10523cs1.f42860g = new CX1[128];
        c10523cs1.f42861h = 0;
        c10523cs1.f42862i = new C11197gz2(c10523cs1);
        this.f4934d = c10523cs1;
        this.f4946p = new C6581fi(c0495hs);
    }

    /* renamed from: n */
    public static int m2575n(Object obj) {
        CX1 cx1 = ((C1150RD) obj).f12955i;
        if (cx1 != null) {
            return (int) (cx1.f1988e + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* renamed from: a */
    public final CX1 m2576a(int i) {
        C6454dm c6454dm = (C6454dm) this.f4943m.f5794b;
        int i2 = c6454dm.f43601b;
        CX1 cx1 = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            ?? r3 = (Object[]) c6454dm.f43602c;
            ?? r4 = r3[i3];
            r3[i3] = 0;
            c6454dm.f43601b = i3;
            cx1 = r4;
        }
        CX1 cx12 = cx1;
        if (cx12 == null) {
            cx12 = new CX1(i);
            cx12.f1995l = i;
        } else {
            cx12.m1232c();
            cx12.f1995l = i;
        }
        int i4 = this.f4945o;
        int i5 = this.f4931a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.f4931a = i6;
            this.f4944n = (CX1[]) Arrays.copyOf(this.f4944n, i6);
        }
        CX1[] cx1Arr = this.f4944n;
        int i7 = this.f4945o;
        this.f4945o = i7 + 1;
        cx1Arr[i7] = cx12;
        return cx12;
    }

    /* renamed from: b */
    public final void m2577b(CX1 cx1, CX1 cx12, int i, float f, CX1 cx13, CX1 cx14, int i2, int i3) {
        C6581fi m2587l = m2587l();
        if (cx12 == cx13) {
            m2587l.f45129d.m7064g(cx1, 1.0f);
            m2587l.f45129d.m7064g(cx14, 1.0f);
            m2587l.f45129d.m7064g(cx12, -2.0f);
        } else if (f == 0.5f) {
            m2587l.f45129d.m7064g(cx1, 1.0f);
            m2587l.f45129d.m7064g(cx12, -1.0f);
            m2587l.f45129d.m7064g(cx13, -1.0f);
            m2587l.f45129d.m7064g(cx14, 1.0f);
            if (i > 0 || i2 > 0) {
                m2587l.f45127b = (-i) + i2;
            }
        } else if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m2587l.f45129d.m7064g(cx1, -1.0f);
            m2587l.f45129d.m7064g(cx12, 1.0f);
            m2587l.f45127b = i;
        } else if (f >= 1.0f) {
            m2587l.f45129d.m7064g(cx14, -1.0f);
            m2587l.f45129d.m7064g(cx13, 1.0f);
            m2587l.f45127b = -i2;
        } else {
            float f2 = 1.0f - f;
            m2587l.f45129d.m7064g(cx1, f2 * 1.0f);
            m2587l.f45129d.m7064g(cx12, f2 * (-1.0f));
            m2587l.f45129d.m7064g(cx13, (-1.0f) * f);
            m2587l.f45129d.m7064g(cx14, 1.0f * f);
            if (i > 0 || i2 > 0) {
                m2587l.f45127b = (i2 * f) + ((-i) * f2);
            }
        }
        if (i3 != 8) {
            m2587l.m29520a(this, i3);
        }
        m2578c(m2587l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d3, code lost:
    
        if (r4.f1994k <= 1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d6, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e0, code lost:
    
        if (r4.f1994k <= 1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00f5, code lost:
    
        if (r4.f1994k <= 1) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00f8, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0102, code lost:
    
        if (r4.f1994k <= 1) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2578c(p000.C6581fi r18) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.GO0.m2578c(fi):void");
    }

    /* renamed from: d */
    public final void m2579d(CX1 cx1, int i) {
        int i2 = cx1.f1986c;
        if (i2 == -1) {
            cx1.m1233d(this, i);
            for (int i3 = 0; i3 < this.f4933c + 1; i3++) {
                CX1 cx12 = ((CX1[]) this.f4943m.f5795c)[i3];
            }
            return;
        }
        if (i2 == -1) {
            C6581fi m2587l = m2587l();
            m2587l.f45126a = cx1;
            float f = i;
            cx1.f1988e = f;
            m2587l.f45127b = f;
            m2587l.f45130e = true;
            m2578c(m2587l);
            return;
        }
        C6581fi c6581fi = this.f4937g[i2];
        if (c6581fi.f45130e) {
            c6581fi.f45127b = i;
            return;
        }
        if (c6581fi.f45129d.m7061d() == 0) {
            c6581fi.f45130e = true;
            c6581fi.f45127b = i;
            return;
        }
        C6581fi m2587l2 = m2587l();
        if (i < 0) {
            m2587l2.f45127b = i * (-1);
            m2587l2.f45129d.m7064g(cx1, 1.0f);
        } else {
            m2587l2.f45127b = i;
            m2587l2.f45129d.m7064g(cx1, -1.0f);
        }
        m2578c(m2587l2);
    }

    /* renamed from: e */
    public final void m2580e(CX1 cx1, CX1 cx12, int i, int i2) {
        if (i2 == 8 && cx12.f1989f && cx1.f1986c == -1) {
            cx1.m1233d(this, cx12.f1988e + i);
            return;
        }
        C6581fi m2587l = m2587l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            m2587l.f45127b = i;
        }
        if (z) {
            m2587l.f45129d.m7064g(cx1, 1.0f);
            m2587l.f45129d.m7064g(cx12, -1.0f);
        } else {
            m2587l.f45129d.m7064g(cx1, -1.0f);
            m2587l.f45129d.m7064g(cx12, 1.0f);
        }
        if (i2 != 8) {
            m2587l.m29520a(this, i2);
        }
        m2578c(m2587l);
    }

    /* renamed from: f */
    public final void m2581f(CX1 cx1, CX1 cx12, int i, int i2) {
        C6581fi m2587l = m2587l();
        CX1 m2588m = m2588m();
        m2588m.f1987d = 0;
        m2587l.m29521b(cx1, cx12, m2588m, i);
        if (i2 != 8) {
            m2587l.f45129d.m7064g(m2585j(i2), (int) (m2587l.f45129d.m7060c(m2588m) * (-1.0f)));
        }
        m2578c(m2587l);
    }

    /* renamed from: g */
    public final void m2582g(CX1 cx1, CX1 cx12, int i, int i2) {
        C6581fi m2587l = m2587l();
        CX1 m2588m = m2588m();
        m2588m.f1987d = 0;
        m2587l.m29522c(cx1, cx12, m2588m, i);
        if (i2 != 8) {
            m2587l.f45129d.m7064g(m2585j(i2), (int) (m2587l.f45129d.m7060c(m2588m) * (-1.0f)));
        }
        m2578c(m2587l);
    }

    /* renamed from: h */
    public final void m2583h(C6581fi c6581fi) {
        int i;
        if (c6581fi.f45130e) {
            c6581fi.f45126a.m1233d(this, c6581fi.f45127b);
        } else {
            C6581fi[] c6581fiArr = this.f4937g;
            int i2 = this.f4941k;
            c6581fiArr[i2] = c6581fi;
            CX1 cx1 = c6581fi.f45126a;
            cx1.f1986c = i2;
            this.f4941k = i2 + 1;
            cx1.m1234e(this, c6581fi);
        }
        if (this.f4932b) {
            int i3 = 0;
            while (i3 < this.f4941k) {
                if (this.f4937g[i3] == null) {
                    System.out.println("WTF");
                }
                C6581fi c6581fi2 = this.f4937g[i3];
                if (c6581fi2 != null && c6581fi2.f45130e) {
                    c6581fi2.f45126a.m1233d(this, c6581fi2.f45127b);
                    ((C6454dm) this.f4943m.f5793a).m28890D(c6581fi2);
                    this.f4937g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.f4941k;
                        if (i4 >= i) {
                            break;
                        }
                        C6581fi[] c6581fiArr2 = this.f4937g;
                        int i6 = i4 - 1;
                        C6581fi c6581fi3 = c6581fiArr2[i4];
                        c6581fiArr2[i6] = c6581fi3;
                        CX1 cx12 = c6581fi3.f45126a;
                        if (cx12.f1986c == i4) {
                            cx12.f1986c = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f4937g[i5] = null;
                    }
                    this.f4941k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.f4932b = false;
        }
    }

    /* renamed from: i */
    public final void m2584i() {
        for (int i = 0; i < this.f4941k; i++) {
            C6581fi c6581fi = this.f4937g[i];
            c6581fi.f45126a.f1988e = c6581fi.f45127b;
        }
    }

    /* renamed from: j */
    public final CX1 m2585j(int i) {
        if (this.f4940j + 1 >= this.f4936f) {
            m2589o();
        }
        CX1 m2576a = m2576a(4);
        float[] fArr = m2576a.f1991h;
        int i2 = this.f4933c + 1;
        this.f4933c = i2;
        this.f4940j++;
        m2576a.f1985b = i2;
        m2576a.f1987d = i;
        ((CX1[]) this.f4943m.f5795c)[i2] = m2576a;
        C10523cs1 c10523cs1 = this.f4934d;
        c10523cs1.f42862i.f45979b = m2576a;
        Arrays.fill(fArr, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        fArr[m2576a.f1987d] = 1.0f;
        c10523cs1.m28618j(m2576a);
        return m2576a;
    }

    /* renamed from: k */
    public final CX1 m2586k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f4940j + 1 >= this.f4936f) {
            m2589o();
        }
        if (!(obj instanceof C1150RD)) {
            return null;
        }
        C1150RD c1150rd = (C1150RD) obj;
        CX1 cx1 = c1150rd.f12955i;
        if (cx1 == null) {
            c1150rd.m6279k();
            cx1 = c1150rd.f12955i;
        }
        int i = cx1.f1985b;
        C0495HS c0495hs = this.f4943m;
        if (i != -1 && i <= this.f4933c && ((CX1[]) c0495hs.f5795c)[i] != null) {
            return cx1;
        }
        if (i != -1) {
            cx1.m1232c();
        }
        int i2 = this.f4933c + 1;
        this.f4933c = i2;
        this.f4940j++;
        cx1.f1985b = i2;
        cx1.f1995l = 1;
        ((CX1[]) c0495hs.f5795c)[i2] = cx1;
        return cx1;
    }

    /* renamed from: l */
    public final C6581fi m2587l() {
        Object obj;
        C0495HS c0495hs = this.f4943m;
        C6454dm c6454dm = (C6454dm) c0495hs.f5793a;
        int i = c6454dm.f43601b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = (Object[]) c6454dm.f43602c;
            obj = objArr[i2];
            objArr[i2] = null;
            c6454dm.f43601b = i2;
        } else {
            obj = null;
        }
        C6581fi c6581fi = (C6581fi) obj;
        if (c6581fi == null) {
            return new C6581fi(c0495hs);
        }
        c6581fi.f45126a = null;
        c6581fi.f45129d.m7059b();
        c6581fi.f45127b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c6581fi.f45130e = false;
        return c6581fi;
    }

    /* renamed from: m */
    public final CX1 m2588m() {
        if (this.f4940j + 1 >= this.f4936f) {
            m2589o();
        }
        CX1 m2576a = m2576a(3);
        int i = this.f4933c + 1;
        this.f4933c = i;
        this.f4940j++;
        m2576a.f1985b = i;
        ((CX1[]) this.f4943m.f5795c)[i] = m2576a;
        return m2576a;
    }

    /* renamed from: o */
    public final void m2589o() {
        int i = this.f4935e * 2;
        this.f4935e = i;
        this.f4937g = (C6581fi[]) Arrays.copyOf(this.f4937g, i);
        C0495HS c0495hs = this.f4943m;
        c0495hs.f5795c = (CX1[]) Arrays.copyOf((CX1[]) c0495hs.f5795c, this.f4935e);
        int i2 = this.f4935e;
        this.f4939i = new boolean[i2];
        this.f4936f = i2;
        this.f4942l = i2;
    }

    /* renamed from: p */
    public final void m2590p() {
        C10523cs1 c10523cs1 = this.f4934d;
        if (c10523cs1.mo28616e()) {
            m2584i();
            return;
        }
        if (!this.f4938h) {
            m2591q(c10523cs1);
            return;
        }
        for (int i = 0; i < this.f4941k; i++) {
            if (!this.f4937g[i].f45130e) {
                m2591q(c10523cs1);
                return;
            }
        }
        m2584i();
    }

    /* renamed from: q */
    public final void m2591q(C10523cs1 c10523cs1) {
        int i = 0;
        while (true) {
            if (i >= this.f4941k) {
                break;
            }
            C6581fi c6581fi = this.f4937g[i];
            int i2 = 1;
            if (c6581fi.f45126a.f1995l != 1) {
                float f = c6581fi.f45127b;
                float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f3 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.f4941k) {
                            C6581fi c6581fi2 = this.f4937g[i6];
                            if (c6581fi2.f45126a.f1995l != i2 && !c6581fi2.f45130e && c6581fi2.f45127b < f2) {
                                int m7061d = c6581fi2.f45129d.m7061d();
                                int i8 = 0;
                                while (i8 < m7061d) {
                                    CX1 m7062e = c6581fi2.f45129d.m7062e(i8);
                                    float m7060c = c6581fi2.f45129d.m7060c(m7062e);
                                    if (m7060c > f2) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f4 = m7062e.f1990g[i9] / m7060c;
                                            if ((f4 < f3 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = m7062e.f1985b;
                                                i4 = i6;
                                                f3 = f4;
                                            }
                                        }
                                    }
                                    i8++;
                                    f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                }
                            }
                            i6++;
                            f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            C6581fi c6581fi3 = this.f4937g[i4];
                            c6581fi3.f45126a.f1986c = -1;
                            c6581fi3.m29524g(((CX1[]) this.f4943m.f5795c)[i5]);
                            CX1 cx1 = c6581fi3.f45126a;
                            cx1.f1986c = i4;
                            cx1.m1234e(this, c6581fi3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.f4940j / 2) {
                            z = true;
                        }
                        f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        i2 = 1;
                    }
                }
            }
            i++;
        }
        m2592r(c10523cs1);
        m2584i();
    }

    /* renamed from: r */
    public final void m2592r(C6581fi c6581fi) {
        boolean z;
        int i = 0;
        for (int i2 = 0; i2 < this.f4940j; i2++) {
            this.f4939i[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            int i4 = 1;
            i3++;
            if (i3 >= this.f4940j * 2) {
                return;
            }
            CX1 cx1 = c6581fi.f45126a;
            if (cx1 != null) {
                this.f4939i[cx1.f1985b] = true;
            }
            CX1 mo28615d = c6581fi.mo28615d(this.f4939i);
            if (mo28615d != null) {
                boolean[] zArr = this.f4939i;
                int i5 = mo28615d.f1985b;
                if (zArr[i5]) {
                    return;
                } else {
                    zArr[i5] = true;
                }
            }
            if (mo28615d != null) {
                float f = Float.MAX_VALUE;
                int i6 = i;
                int i7 = -1;
                while (i6 < this.f4941k) {
                    C6581fi c6581fi2 = this.f4937g[i6];
                    if (c6581fi2.f45126a.f1995l != i4 && !c6581fi2.f45130e) {
                        C1309Th c1309Th = c6581fi2.f45129d;
                        int i8 = c1309Th.f14915h;
                        if (i8 != -1) {
                            for (int i9 = 0; i8 != -1 && i9 < c1309Th.f14908a; i9++) {
                                if (c1309Th.f14912e[i8] == mo28615d.f1985b) {
                                    z = true;
                                    break;
                                }
                                i8 = c1309Th.f14913f[i8];
                            }
                        }
                        z = false;
                        if (z) {
                            float m7060c = c6581fi2.f45129d.m7060c(mo28615d);
                            if (m7060c < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                float f2 = (-c6581fi2.f45127b) / m7060c;
                                if (f2 < f) {
                                    f = f2;
                                    i7 = i6;
                                }
                            }
                        }
                    }
                    i6++;
                    i4 = 1;
                }
                if (i7 > -1) {
                    C6581fi c6581fi3 = this.f4937g[i7];
                    c6581fi3.f45126a.f1986c = -1;
                    c6581fi3.m29524g(mo28615d);
                    CX1 cx12 = c6581fi3.f45126a;
                    cx12.f1986c = i7;
                    cx12.m1234e(this, c6581fi3);
                }
            } else {
                z2 = true;
            }
            i = 0;
        }
    }

    /* renamed from: s */
    public final void m2593s() {
        for (int i = 0; i < this.f4941k; i++) {
            C6581fi c6581fi = this.f4937g[i];
            if (c6581fi != null) {
                ((C6454dm) this.f4943m.f5793a).m28890D(c6581fi);
            }
            this.f4937g[i] = null;
        }
    }

    /* renamed from: t */
    public final void m2594t() {
        C0495HS c0495hs;
        int i = 0;
        while (true) {
            c0495hs = this.f4943m;
            CX1[] cx1Arr = (CX1[]) c0495hs.f5795c;
            if (i >= cx1Arr.length) {
                break;
            }
            CX1 cx1 = cx1Arr[i];
            if (cx1 != null) {
                cx1.m1232c();
            }
            i++;
        }
        C6454dm c6454dm = (C6454dm) c0495hs.f5794b;
        CX1[] cx1Arr2 = this.f4944n;
        int i2 = this.f4945o;
        c6454dm.getClass();
        if (i2 > cx1Arr2.length) {
            i2 = cx1Arr2.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            CX1 cx12 = cx1Arr2[i3];
            int i4 = c6454dm.f43601b;
            Object[] objArr = (Object[]) c6454dm.f43602c;
            if (i4 < objArr.length) {
                objArr[i4] = cx12;
                c6454dm.f43601b = i4 + 1;
            }
        }
        this.f4945o = 0;
        Arrays.fill((CX1[]) c0495hs.f5795c, (Object) null);
        this.f4933c = 0;
        C10523cs1 c10523cs1 = this.f4934d;
        c10523cs1.f42861h = 0;
        c10523cs1.f45127b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f4940j = 1;
        for (int i5 = 0; i5 < this.f4941k; i5++) {
            C6581fi c6581fi = this.f4937g[i5];
        }
        m2593s();
        this.f4941k = 0;
        this.f4946p = new C6581fi(c0495hs);
    }
}
