package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import p000.GD0;

/* renamed from: com.ironsource.ye */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5445ye {

    /* renamed from: o */
    private static final int f38299o = 0;

    /* renamed from: a */
    private ArrayList<C3336Cd> f38300a;

    /* renamed from: b */
    private C3737Z1 f38301b;

    /* renamed from: c */
    private int f38302c;

    /* renamed from: d */
    private boolean f38303d;

    /* renamed from: e */
    private int f38304e;

    /* renamed from: f */
    private int f38305f;

    /* renamed from: g */
    private int f38306g;

    /* renamed from: h */
    private long f38307h;

    /* renamed from: i */
    private boolean f38308i;

    /* renamed from: j */
    private boolean f38309j;

    /* renamed from: k */
    private boolean f38310k;

    /* renamed from: l */
    private C3336Cd f38311l;

    /* renamed from: m */
    private C3451J2 f38312m;

    /* renamed from: n */
    private boolean f38313n;

    public C5445ye() {
        this.f38300a = new ArrayList<>();
        this.f38301b = new C3737Z1();
    }

    /* renamed from: a */
    public void m24845a(C3336Cd c3336Cd) {
        if (c3336Cd != null) {
            this.f38300a.add(c3336Cd);
            if (this.f38311l == null) {
                this.f38311l = c3336Cd;
            } else if (c3336Cd.m18018a(0)) {
                this.f38311l = c3336Cd;
            }
        }
    }

    /* renamed from: b */
    public int m24846b() {
        return this.f38306g;
    }

    /* renamed from: c */
    public int m24847c() {
        return this.f38305f;
    }

    /* renamed from: d */
    public boolean m24848d() {
        return this.f38313n;
    }

    /* renamed from: e */
    public ArrayList<C3336Cd> m24849e() {
        return this.f38300a;
    }

    /* renamed from: f */
    public boolean m24850f() {
        return this.f38308i;
    }

    /* renamed from: g */
    public int m24851g() {
        return this.f38302c;
    }

    /* renamed from: h */
    public int m24852h() {
        return this.f38304e;
    }

    /* renamed from: i */
    public long m24853i() {
        return TimeUnit.SECONDS.toMillis(this.f38304e);
    }

    /* renamed from: j */
    public boolean m24854j() {
        return this.f38303d;
    }

    /* renamed from: k */
    public C3451J2 m24855k() {
        return this.f38312m;
    }

    /* renamed from: l */
    public long m24856l() {
        return this.f38307h;
    }

    /* renamed from: m */
    public C3737Z1 m24857m() {
        return this.f38301b;
    }

    /* renamed from: n */
    public boolean m24858n() {
        return this.f38310k;
    }

    /* renamed from: o */
    public boolean m24859o() {
        return this.f38309j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RewardedVideoConfigurations{parallelLoad=");
        sb.append(this.f38302c);
        sb.append(", bidderExclusive=");
        return GD0.m2532n(sb, this.f38303d, '}');
    }

    public C5445ye(int i, boolean z, int i2, int i3, C3737Z1 c3737z1, C3451J2 c3451j2, int i4, boolean z2, long j, boolean z3, boolean z4, boolean z5) {
        this.f38300a = new ArrayList<>();
        this.f38302c = i;
        this.f38303d = z;
        this.f38304e = i2;
        this.f38301b = c3737z1;
        this.f38305f = i3;
        this.f38312m = c3451j2;
        this.f38306g = i4;
        this.f38313n = z2;
        this.f38307h = j;
        this.f38308i = z3;
        this.f38309j = z4;
        this.f38310k = z5;
    }

    /* renamed from: a */
    public C3336Cd m24844a(String str) {
        Iterator<C3336Cd> it = this.f38300a.iterator();
        while (it.hasNext()) {
            C3336Cd next = it.next();
            if (next.m18020c().equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public C3336Cd m24843a() {
        Iterator<C3336Cd> it = this.f38300a.iterator();
        while (it.hasNext()) {
            C3336Cd next = it.next();
            if (next.m18021d()) {
                return next;
            }
        }
        return this.f38311l;
    }
}
