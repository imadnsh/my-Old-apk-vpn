package com.ironsource;

import p000.AbstractC0804Lz;
import p000.GD0;

/* renamed from: com.ironsource.L1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3486L1 {

    /* renamed from: a */
    private final int f28855a;

    /* renamed from: b */
    private final int f28856b;

    /* renamed from: c */
    private final int f28857c;

    /* renamed from: d */
    private final int f28858d;

    /* renamed from: e */
    private final int f28859e;

    /* renamed from: f */
    private final int f28860f;

    public C3486L1(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f28855a = i;
        this.f28856b = i2;
        this.f28857c = i3;
        this.f28858d = i4;
        this.f28859e = i5;
        this.f28860f = i6;
    }

    /* renamed from: a */
    public final int m18900a() {
        return this.f28855a;
    }

    /* renamed from: b */
    public final int m18902b() {
        return this.f28856b;
    }

    /* renamed from: c */
    public final int m18903c() {
        return this.f28857c;
    }

    /* renamed from: d */
    public final int m18904d() {
        return this.f28858d;
    }

    /* renamed from: e */
    public final int m18905e() {
        return this.f28859e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3486L1)) {
            return false;
        }
        C3486L1 c3486l1 = (C3486L1) obj;
        return this.f28855a == c3486l1.f28855a && this.f28856b == c3486l1.f28856b && this.f28857c == c3486l1.f28857c && this.f28858d == c3486l1.f28858d && this.f28859e == c3486l1.f28859e && this.f28860f == c3486l1.f28860f;
    }

    /* renamed from: f */
    public final int m18906f() {
        return this.f28860f;
    }

    /* renamed from: g */
    public final int m18907g() {
        return this.f28860f;
    }

    /* renamed from: h */
    public final int m18908h() {
        return this.f28858d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f28860f) + GD0.m2519a(this.f28859e, GD0.m2519a(this.f28858d, GD0.m2519a(this.f28857c, GD0.m2519a(this.f28856b, Integer.hashCode(this.f28855a) * 31, 31), 31), 31), 31);
    }

    /* renamed from: i */
    public final int m18909i() {
        return this.f28859e;
    }

    /* renamed from: j */
    public final int m18910j() {
        return this.f28855a;
    }

    /* renamed from: k */
    public final int m18911k() {
        return this.f28857c;
    }

    /* renamed from: l */
    public final int m18912l() {
        return this.f28856b;
    }

    public String toString() {
        int i = this.f28855a;
        int i2 = this.f28856b;
        int i3 = this.f28857c;
        int i4 = this.f28858d;
        int i5 = this.f28859e;
        int i6 = this.f28860f;
        StringBuilder m2533o = GD0.m2533o(i, "AnrScanSummary(totalAnrRecords=", i2, ", withoutTrace=", ", withoutSdkFrame=");
        AbstractC0804Lz.m4601r(i3, i4, ", staleAnrRecords=", ", staleUnknownRecords=", m2533o);
        m2533o.append(i5);
        m2533o.append(", reported=");
        m2533o.append(i6);
        m2533o.append(")");
        return m2533o.toString();
    }

    /* renamed from: a */
    public final C3486L1 m18901a(int i, int i2, int i3, int i4, int i5, int i6) {
        return new C3486L1(i, i2, i3, i4, i5, i6);
    }

    /* renamed from: a */
    public static /* synthetic */ C3486L1 m18899a(C3486L1 c3486l1, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = c3486l1.f28855a;
        }
        if ((i7 & 2) != 0) {
            i2 = c3486l1.f28856b;
        }
        if ((i7 & 4) != 0) {
            i3 = c3486l1.f28857c;
        }
        if ((i7 & 8) != 0) {
            i4 = c3486l1.f28858d;
        }
        if ((i7 & 16) != 0) {
            i5 = c3486l1.f28859e;
        }
        if ((i7 & 32) != 0) {
            i6 = c3486l1.f28860f;
        }
        int i8 = i5;
        int i9 = i6;
        return c3486l1.m18901a(i, i2, i3, i4, i8, i9);
    }
}
