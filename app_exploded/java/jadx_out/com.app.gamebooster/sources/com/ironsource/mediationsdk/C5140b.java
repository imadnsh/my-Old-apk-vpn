package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.C5177q;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.mediationsdk.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C5140b {

    /* renamed from: a */
    private final C5177q.d f36159a;

    /* renamed from: b */
    private final boolean f36160b;

    /* renamed from: c */
    private final boolean f36161c;

    /* renamed from: d */
    private final boolean f36162d;

    public C5140b(C5177q.d dVar, boolean z, boolean z2, boolean z3) {
        AbstractC10379bz0.m10865q(dVar, "sdkState");
        this.f36159a = dVar;
        this.f36160b = z;
        this.f36161c = z2;
        this.f36162d = z3;
    }

    /* renamed from: a */
    public final C5177q.d m22494a() {
        return this.f36159a;
    }

    /* renamed from: b */
    public final boolean m22495b() {
        return this.f36160b;
    }

    /* renamed from: c */
    public final boolean m22496c() {
        return this.f36161c;
    }

    /* renamed from: d */
    public final boolean m22497d() {
        return this.f36162d;
    }

    /* renamed from: e */
    public final C5177q.d m22498e() {
        return this.f36159a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5140b)) {
            return false;
        }
        C5140b c5140b = (C5140b) obj;
        return this.f36159a == c5140b.f36159a && this.f36160b == c5140b.f36160b && this.f36161c == c5140b.f36161c && this.f36162d == c5140b.f36162d;
    }

    /* renamed from: f */
    public final boolean m22499f() {
        return this.f36162d;
    }

    /* renamed from: g */
    public final boolean m22500g() {
        return this.f36161c;
    }

    /* renamed from: h */
    public final boolean m22501h() {
        return this.f36160b;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f36162d) + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(this.f36159a.hashCode() * 31, 31, this.f36160b), 31, this.f36161c);
    }

    public String toString() {
        return "AdUnitInitStateInfo(sdkState=" + this.f36159a + ", isRetryForMoreThan15Secs=" + this.f36160b + ", isDemandOnlyInitRequested=" + this.f36161c + ", isAdUnitInitRequested=" + this.f36162d + ")";
    }

    /* renamed from: a */
    public final C5140b m22493a(C5177q.d dVar, boolean z, boolean z2, boolean z3) {
        AbstractC10379bz0.m10865q(dVar, "sdkState");
        return new C5140b(dVar, z, z2, z3);
    }

    /* renamed from: a */
    public static /* synthetic */ C5140b m22492a(C5140b c5140b, C5177q.d dVar, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            dVar = c5140b.f36159a;
        }
        if ((i & 2) != 0) {
            z = c5140b.f36160b;
        }
        if ((i & 4) != 0) {
            z2 = c5140b.f36161c;
        }
        if ((i & 8) != 0) {
            z3 = c5140b.f36162d;
        }
        return c5140b.m22493a(dVar, z, z2, z3);
    }
}
