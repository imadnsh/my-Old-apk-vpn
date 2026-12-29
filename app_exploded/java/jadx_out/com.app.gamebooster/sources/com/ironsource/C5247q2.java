package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;
import p000.GD0;

/* renamed from: com.ironsource.q2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5247q2 {

    /* renamed from: a */
    private final int f37057a;

    /* renamed from: b */
    private final String f37058b;

    /* renamed from: c */
    private final int f37059c;

    /* renamed from: d */
    private final String f37060d;

    /* renamed from: e */
    private final long f37061e;

    /* renamed from: f */
    private final C5419x6 f37062f;

    public C5247q2(int i, String str, int i2, String str2, long j, C5419x6 c5419x6) {
        AbstractC10379bz0.m10865q(str2, IronSourceConstants.AUCTION_FALLBACK);
        this.f37057a = i;
        this.f37058b = str;
        this.f37059c = i2;
        this.f37060d = str2;
        this.f37061e = j;
        this.f37062f = c5419x6;
    }

    /* renamed from: a */
    public final int m23438a() {
        return this.f37057a;
    }

    /* renamed from: b */
    public final String m23440b() {
        return this.f37058b;
    }

    /* renamed from: c */
    public final int m23441c() {
        return this.f37059c;
    }

    /* renamed from: d */
    public final String m23442d() {
        return this.f37060d;
    }

    /* renamed from: e */
    public final long m23443e() {
        return this.f37061e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5247q2)) {
            return false;
        }
        C5247q2 c5247q2 = (C5247q2) obj;
        return this.f37057a == c5247q2.f37057a && AbstractC10379bz0.m10859k(this.f37058b, c5247q2.f37058b) && this.f37059c == c5247q2.f37059c && AbstractC10379bz0.m10859k(this.f37060d, c5247q2.f37060d) && this.f37061e == c5247q2.f37061e && AbstractC10379bz0.m10859k(this.f37062f, c5247q2.f37062f);
    }

    /* renamed from: f */
    public final C5419x6 m23444f() {
        return this.f37062f;
    }

    /* renamed from: g */
    public final String m23445g() {
        return this.f37060d;
    }

    /* renamed from: h */
    public final int m23446h() {
        return this.f37059c;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.f37057a) * 31;
        String str = this.f37058b;
        int m4799f = AbstractC9327Mm1.m4799f(AbstractC13186t92.m34585c(GD0.m2519a(this.f37059c, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f37060d), 31, this.f37061e);
        C5419x6 c5419x6 = this.f37062f;
        return m4799f + (c5419x6 != null ? c5419x6.hashCode() : 0);
    }

    /* renamed from: i */
    public final long m23447i() {
        return this.f37061e;
    }

    /* renamed from: j */
    public final int m23448j() {
        return this.f37057a;
    }

    /* renamed from: k */
    public final String m23449k() {
        return this.f37058b;
    }

    /* renamed from: l */
    public final C5419x6 m23450l() {
        return this.f37062f;
    }

    public String toString() {
        return "AuctionFailureResult(errorCode=" + this.f37057a + ", errorMessage=" + this.f37058b + ", auctionTrial=" + this.f37059c + ", auctionFallback=" + this.f37060d + ", elapsedTime=" + this.f37061e + ", preloadedInstance=" + this.f37062f + ")";
    }

    /* renamed from: a */
    public final C5247q2 m23439a(int i, String str, int i2, String str2, long j, C5419x6 c5419x6) {
        AbstractC10379bz0.m10865q(str2, IronSourceConstants.AUCTION_FALLBACK);
        return new C5247q2(i, str, i2, str2, j, c5419x6);
    }

    /* renamed from: a */
    public static /* synthetic */ C5247q2 m23437a(C5247q2 c5247q2, int i, String str, int i2, String str2, long j, C5419x6 c5419x6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = c5247q2.f37057a;
        }
        if ((i3 & 2) != 0) {
            str = c5247q2.f37058b;
        }
        if ((i3 & 4) != 0) {
            i2 = c5247q2.f37059c;
        }
        if ((i3 & 8) != 0) {
            str2 = c5247q2.f37060d;
        }
        if ((i3 & 16) != 0) {
            j = c5247q2.f37061e;
        }
        if ((i3 & 32) != 0) {
            c5419x6 = c5247q2.f37062f;
        }
        C5419x6 c5419x62 = c5419x6;
        long j2 = j;
        return c5247q2.m23439a(i, str, i2, str2, j2, c5419x62);
    }

    public /* synthetic */ C5247q2(int i, String str, int i2, String str2, long j, C5419x6 c5419x6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, str2, j, (i3 & 32) != 0 ? null : c5419x6);
    }
}
