package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import p000.GD0;

/* renamed from: com.ironsource.X9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3709X9 {

    /* renamed from: n */
    private static final int f30176n = 0;

    /* renamed from: a */
    private ArrayList<C4917ba> f30177a;

    /* renamed from: b */
    private C3737Z1 f30178b;

    /* renamed from: c */
    private int f30179c;

    /* renamed from: d */
    private boolean f30180d;

    /* renamed from: e */
    private int f30181e;

    /* renamed from: f */
    private int f30182f;

    /* renamed from: g */
    private C3451J2 f30183g;

    /* renamed from: h */
    private boolean f30184h;

    /* renamed from: i */
    private long f30185i;

    /* renamed from: j */
    private boolean f30186j;

    /* renamed from: k */
    private boolean f30187k;

    /* renamed from: l */
    private boolean f30188l;

    /* renamed from: m */
    private C4917ba f30189m;

    public C3709X9() {
        this.f30177a = new ArrayList<>();
        this.f30178b = new C3737Z1();
        this.f30183g = new C3451J2();
    }

    /* renamed from: a */
    public void m20176a(C4917ba c4917ba) {
        if (c4917ba != null) {
            this.f30177a.add(c4917ba);
            if (this.f30189m == null) {
                this.f30189m = c4917ba;
            } else if (c4917ba.m18018a(0)) {
                this.f30189m = c4917ba;
            }
        }
    }

    /* renamed from: b */
    public int m20177b() {
        return this.f30182f;
    }

    /* renamed from: c */
    public int m20178c() {
        return this.f30179c;
    }

    /* renamed from: d */
    public int m20179d() {
        return this.f30181e;
    }

    /* renamed from: e */
    public long m20180e() {
        return TimeUnit.SECONDS.toMillis(this.f30181e);
    }

    /* renamed from: f */
    public boolean m20181f() {
        return this.f30180d;
    }

    /* renamed from: g */
    public C3451J2 m20182g() {
        return this.f30183g;
    }

    /* renamed from: h */
    public long m20183h() {
        return this.f30185i;
    }

    /* renamed from: i */
    public C3737Z1 m20184i() {
        return this.f30178b;
    }

    /* renamed from: j */
    public boolean m20185j() {
        return this.f30184h;
    }

    /* renamed from: k */
    public boolean m20186k() {
        return this.f30186j;
    }

    /* renamed from: l */
    public boolean m20187l() {
        return this.f30188l;
    }

    /* renamed from: m */
    public boolean m20188m() {
        return this.f30187k;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InterstitialConfigurations{parallelLoad=");
        sb.append(this.f30179c);
        sb.append(", bidderExclusive=");
        return GD0.m2532n(sb, this.f30180d, '}');
    }

    public C3709X9(int i, boolean z, int i2, C3737Z1 c3737z1, C3451J2 c3451j2, int i3, boolean z2, long j, boolean z3, boolean z4, boolean z5) {
        this.f30177a = new ArrayList<>();
        this.f30179c = i;
        this.f30180d = z;
        this.f30181e = i2;
        this.f30178b = c3737z1;
        this.f30183g = c3451j2;
        this.f30186j = z3;
        this.f30187k = z4;
        this.f30182f = i3;
        this.f30184h = z2;
        this.f30185i = j;
        this.f30188l = z5;
    }

    /* renamed from: a */
    public C4917ba m20175a(String str) {
        Iterator<C4917ba> it = this.f30177a.iterator();
        while (it.hasNext()) {
            C4917ba next = it.next();
            if (next.m18020c().equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public C4917ba m20174a() {
        Iterator<C4917ba> it = this.f30177a.iterator();
        while (it.hasNext()) {
            C4917ba next = it.next();
            if (next.m18021d()) {
                return next;
            }
        }
        return this.f30189m;
    }
}
