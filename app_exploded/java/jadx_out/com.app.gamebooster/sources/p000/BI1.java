package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BI1 implements InterfaceC13592vi0 {

    /* renamed from: a */
    public int f945a;

    /* renamed from: b */
    public float f946b = 1.0f;

    /* renamed from: c */
    public float f947c = 1.0f;

    /* renamed from: d */
    public float f948d = 1.0f;

    /* renamed from: e */
    public float f949e;

    /* renamed from: f */
    public float f950f;

    /* renamed from: g */
    public long f951g;

    /* renamed from: h */
    public long f952h;

    /* renamed from: i */
    public float f953i;

    /* renamed from: j */
    public float f954j;

    /* renamed from: k */
    public float f955k;

    /* renamed from: l */
    public long f956l;

    /* renamed from: m */
    public AS1 f957m;

    /* renamed from: n */
    public boolean f958n;

    /* renamed from: o */
    public int f959o;

    /* renamed from: p */
    public long f960p;

    /* renamed from: q */
    public InterfaceC2015cR f961q;

    /* renamed from: r */
    public EnumC10270bJ0 f962r;

    /* renamed from: s */
    public int f963s;

    /* renamed from: t */
    public AbstractC13590vh1 f964t;

    public BI1() {
        long j = AbstractC13755wi0.f59897a;
        this.f951g = j;
        this.f952h = j;
        this.f955k = 8.0f;
        this.f956l = Gd2.f5153b;
        this.f957m = AbstractC6490eM.f44028d;
        this.f959o = 0;
        this.f960p = 9205357640488583168L;
        this.f961q = AbstractC8978Ga2.m2686b();
        this.f962r = EnumC10270bJ0.f21742a;
        this.f963s = 3;
    }

    /* renamed from: a */
    public final void m496a() {
        m503o(1.0f);
        m504q(1.0f);
        m497c(1.0f);
        m509y(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        m505t(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        long j = AbstractC13755wi0.f59897a;
        m499f(j);
        m507w(j);
        m502m(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (this.f954j != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.f945a |= 1024;
            this.f954j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        m500j(8.0f);
        m508x(Gd2.f5153b);
        m506v(AbstractC6490eM.f44028d);
        m501k(false);
        if (this.f963s != 3) {
            this.f945a |= 524288;
            this.f963s = 3;
        }
        if (this.f959o != 0) {
            this.f945a |= 32768;
            this.f959o = 0;
        }
        this.f960p = 9205357640488583168L;
        this.f964t = null;
        this.f945a = 0;
    }

    /* renamed from: c */
    public final void m497c(float f) {
        if (this.f948d == f) {
            return;
        }
        this.f945a |= 4;
        this.f948d = f;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f961q.mo498d0();
    }

    /* renamed from: f */
    public final void m499f(long j) {
        if (C8604zz.m36409c(this.f951g, j)) {
            return;
        }
        this.f945a |= 64;
        this.f951g = j;
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f961q.getDensity();
    }

    /* renamed from: j */
    public final void m500j(float f) {
        if (this.f955k == f) {
            return;
        }
        this.f945a |= 2048;
        this.f955k = f;
    }

    /* renamed from: k */
    public final void m501k(boolean z) {
        if (this.f958n != z) {
            this.f945a |= 16384;
            this.f958n = z;
        }
    }

    /* renamed from: m */
    public final void m502m(float f) {
        if (this.f953i == f) {
            return;
        }
        this.f945a |= 256;
        this.f953i = f;
    }

    /* renamed from: o */
    public final void m503o(float f) {
        if (this.f946b == f) {
            return;
        }
        this.f945a |= 1;
        this.f946b = f;
    }

    /* renamed from: q */
    public final void m504q(float f) {
        if (this.f947c == f) {
            return;
        }
        this.f945a |= 2;
        this.f947c = f;
    }

    /* renamed from: t */
    public final void m505t(float f) {
        if (this.f950f == f) {
            return;
        }
        this.f945a |= 32;
        this.f950f = f;
    }

    /* renamed from: v */
    public final void m506v(AS1 as1) {
        if (AbstractC10379bz0.m10859k(this.f957m, as1)) {
            return;
        }
        this.f945a |= 8192;
        this.f957m = as1;
    }

    /* renamed from: w */
    public final void m507w(long j) {
        if (C8604zz.m36409c(this.f952h, j)) {
            return;
        }
        this.f945a |= 128;
        this.f952h = j;
    }

    /* renamed from: x */
    public final void m508x(long j) {
        if (Gd2.m2741a(this.f956l, j)) {
            return;
        }
        this.f945a |= 4096;
        this.f956l = j;
    }

    /* renamed from: y */
    public final void m509y(float f) {
        if (this.f949e == f) {
            return;
        }
        this.f945a |= 16;
        this.f949e = f;
    }
}
