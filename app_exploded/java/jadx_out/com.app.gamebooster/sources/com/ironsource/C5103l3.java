package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import p000.GD0;

/* renamed from: com.ironsource.l3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5103l3 {

    /* renamed from: p */
    private static final int f35431p = 0;

    /* renamed from: a */
    private C3737Z1 f35432a;

    /* renamed from: b */
    private int f35433b;

    /* renamed from: c */
    private long f35434c;

    /* renamed from: d */
    private boolean f35435d;

    /* renamed from: e */
    private ArrayList<C5378v3> f35436e;

    /* renamed from: f */
    private C5378v3 f35437f;

    /* renamed from: g */
    private int f35438g;

    /* renamed from: h */
    private int f35439h;

    /* renamed from: i */
    private C3451J2 f35440i;

    /* renamed from: j */
    private boolean f35441j;

    /* renamed from: k */
    private long f35442k;

    /* renamed from: l */
    private boolean f35443l;

    /* renamed from: m */
    private boolean f35444m;

    /* renamed from: n */
    private boolean f35445n;

    /* renamed from: o */
    private long f35446o;

    public C5103l3() {
        this.f35432a = new C3737Z1();
        this.f35436e = new ArrayList<>();
    }

    /* renamed from: a */
    public int m22224a() {
        return this.f35433b;
    }

    /* renamed from: b */
    public long m22227b() {
        return this.f35434c;
    }

    /* renamed from: c */
    public boolean m22228c() {
        return this.f35435d;
    }

    /* renamed from: d */
    public C3451J2 m22229d() {
        return this.f35440i;
    }

    /* renamed from: e */
    public long m22230e() {
        return this.f35442k;
    }

    /* renamed from: f */
    public int m22231f() {
        return this.f35439h;
    }

    /* renamed from: g */
    public C3737Z1 m22232g() {
        return this.f35432a;
    }

    /* renamed from: h */
    public int m22233h() {
        return this.f35438g;
    }

    /* renamed from: i */
    public C5378v3 m22234i() {
        Iterator<C5378v3> it = this.f35436e.iterator();
        while (it.hasNext()) {
            C5378v3 next = it.next();
            if (next.m18021d()) {
                return next;
            }
        }
        C5378v3 c5378v3 = this.f35437f;
        return c5378v3 != null ? c5378v3 : new C5454z5();
    }

    /* renamed from: j */
    public long m22235j() {
        return this.f35446o;
    }

    /* renamed from: k */
    public boolean m22236k() {
        return this.f35441j;
    }

    /* renamed from: l */
    public boolean m22237l() {
        return this.f35443l;
    }

    /* renamed from: m */
    public boolean m22238m() {
        return this.f35445n;
    }

    /* renamed from: n */
    public boolean m22239n() {
        return this.f35444m;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BannerConfigurations{parallelLoad=");
        sb.append(this.f35433b);
        sb.append(", bidderExclusive=");
        return GD0.m2532n(sb, this.f35435d, '}');
    }

    /* renamed from: a */
    public void m22226a(C5378v3 c5378v3) {
        if (c5378v3 != null) {
            this.f35436e.add(c5378v3);
            if (this.f35437f == null) {
                this.f35437f = c5378v3;
            } else if (c5378v3.m18018a(0)) {
                this.f35437f = c5378v3;
            }
        }
    }

    public C5103l3(int i, long j, boolean z, C3737Z1 c3737z1, int i2, C3451J2 c3451j2, int i3, boolean z2, long j2, boolean z3, boolean z4, boolean z5, long j3) {
        this.f35436e = new ArrayList<>();
        this.f35433b = i;
        this.f35434c = j;
        this.f35435d = z;
        this.f35432a = c3737z1;
        this.f35438g = i2;
        this.f35439h = i3;
        this.f35440i = c3451j2;
        this.f35441j = z2;
        this.f35442k = j2;
        this.f35443l = z3;
        this.f35444m = z4;
        this.f35445n = z5;
        this.f35446o = j3;
    }

    /* renamed from: a */
    public C5378v3 m22225a(String str) {
        Iterator<C5378v3> it = this.f35436e.iterator();
        while (it.hasNext()) {
            C5378v3 next = it.next();
            if (next.m18020c().equals(str)) {
                return next;
            }
        }
        return null;
    }
}
