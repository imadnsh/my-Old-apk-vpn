package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.p0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5226p0 {

    /* renamed from: a */
    private final Long f36973a;

    /* renamed from: b */
    private final long f36974b;

    /* renamed from: c */
    private final long f36975c;

    /* renamed from: d */
    private final Long f36976d;

    /* renamed from: e */
    private final Long f36977e;

    /* renamed from: f */
    private final Long f36978f;

    /* renamed from: g */
    private final Long f36979g;

    /* renamed from: h */
    private final Long f36980h;

    /* renamed from: i */
    private final Long f36981i;

    public C5226p0() {
        this(null, 0L, 0L, null, null, null, null, null, null, 511, null);
    }

    /* renamed from: a */
    public final Long m23367a() {
        return this.f36973a;
    }

    /* renamed from: b */
    public final long m23368b() {
        return this.f36974b;
    }

    /* renamed from: c */
    public final long m23369c() {
        return this.f36975c;
    }

    /* renamed from: d */
    public final Long m23370d() {
        return this.f36976d;
    }

    /* renamed from: e */
    public final Long m23371e() {
        return this.f36977e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5226p0)) {
            return false;
        }
        C5226p0 c5226p0 = (C5226p0) obj;
        return AbstractC10379bz0.m10859k(this.f36973a, c5226p0.f36973a) && this.f36974b == c5226p0.f36974b && this.f36975c == c5226p0.f36975c && AbstractC10379bz0.m10859k(this.f36976d, c5226p0.f36976d) && AbstractC10379bz0.m10859k(this.f36977e, c5226p0.f36977e) && AbstractC10379bz0.m10859k(this.f36978f, c5226p0.f36978f) && AbstractC10379bz0.m10859k(this.f36979g, c5226p0.f36979g) && AbstractC10379bz0.m10859k(this.f36980h, c5226p0.f36980h) && AbstractC10379bz0.m10859k(this.f36981i, c5226p0.f36981i);
    }

    /* renamed from: f */
    public final Long m23372f() {
        return this.f36978f;
    }

    /* renamed from: g */
    public final Long m23373g() {
        return this.f36979g;
    }

    /* renamed from: h */
    public final Long m23374h() {
        return this.f36980h;
    }

    public int hashCode() {
        Long l = this.f36973a;
        int m4799f = AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f((l == null ? 0 : l.hashCode()) * 31, 31, this.f36974b), 31, this.f36975c);
        Long l2 = this.f36976d;
        int hashCode = (m4799f + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f36977e;
        int hashCode2 = (hashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f36978f;
        int hashCode3 = (hashCode2 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.f36979g;
        int hashCode4 = (hashCode3 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.f36980h;
        int hashCode5 = (hashCode4 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.f36981i;
        return hashCode5 + (l7 != null ? l7.hashCode() : 0);
    }

    /* renamed from: i */
    public final Long m23375i() {
        return this.f36981i;
    }

    /* renamed from: j */
    public final Long m23376j() {
        return this.f36976d;
    }

    /* renamed from: k */
    public final Long m23377k() {
        return this.f36973a;
    }

    /* renamed from: l */
    public final Long m23378l() {
        return this.f36978f;
    }

    /* renamed from: m */
    public final long m23379m() {
        return this.f36975c;
    }

    /* renamed from: n */
    public final Long m23380n() {
        return this.f36979g;
    }

    /* renamed from: o */
    public final Long m23381o() {
        return this.f36981i;
    }

    /* renamed from: p */
    public final Long m23382p() {
        return this.f36980h;
    }

    /* renamed from: q */
    public final long m23383q() {
        return this.f36974b;
    }

    /* renamed from: r */
    public final Long m23384r() {
        return this.f36977e;
    }

    public String toString() {
        Long l = this.f36973a;
        long j = this.f36974b;
        long j2 = this.f36975c;
        Long l2 = this.f36976d;
        Long l3 = this.f36977e;
        Long l4 = this.f36978f;
        Long l5 = this.f36979g;
        Long l6 = this.f36980h;
        Long l7 = this.f36981i;
        StringBuilder sb = new StringBuilder("AdSignalsPersistedState(lastRequestTimeSec=");
        sb.append(l);
        sb.append(", requestCount=");
        sb.append(j);
        AbstractC0804Lz.m4607x(sb, ", playTimeTotalMs=", j2, ", impressionStartTimeSec=");
        sb.append(l2);
        sb.append(", requestCountAtImpression=");
        sb.append(l3);
        sb.append(", playTimeAtImpressionMs=");
        sb.append(l4);
        sb.append(", previousImpressionStartTimeSec=");
        sb.append(l5);
        sb.append(", previousRequestCountAtImpression=");
        sb.append(l6);
        sb.append(", previousPlayTimeAtImpressionMs=");
        sb.append(l7);
        sb.append(")");
        return sb.toString();
    }

    public C5226p0(Long l, long j, long j2, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7) {
        this.f36973a = l;
        this.f36974b = j;
        this.f36975c = j2;
        this.f36976d = l2;
        this.f36977e = l3;
        this.f36978f = l4;
        this.f36979g = l5;
        this.f36980h = l6;
        this.f36981i = l7;
    }

    /* renamed from: a */
    public final C5226p0 m23366a(Long l, long j, long j2, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7) {
        return new C5226p0(l, j, j2, l2, l3, l4, l5, l6, l7);
    }

    /* renamed from: a */
    public static /* synthetic */ C5226p0 m23365a(C5226p0 c5226p0, Long l, long j, long j2, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, int i, Object obj) {
        if ((i & 1) != 0) {
            l = c5226p0.f36973a;
        }
        if ((i & 2) != 0) {
            j = c5226p0.f36974b;
        }
        if ((i & 4) != 0) {
            j2 = c5226p0.f36975c;
        }
        if ((i & 8) != 0) {
            l2 = c5226p0.f36976d;
        }
        if ((i & 16) != 0) {
            l3 = c5226p0.f36977e;
        }
        if ((i & 32) != 0) {
            l4 = c5226p0.f36978f;
        }
        if ((i & 64) != 0) {
            l5 = c5226p0.f36979g;
        }
        if ((i & 128) != 0) {
            l6 = c5226p0.f36980h;
        }
        if ((i & 256) != 0) {
            l7 = c5226p0.f36981i;
        }
        Long l8 = l6;
        Long l9 = l7;
        long j3 = j2;
        return c5226p0.m23366a(l, j, j3, l2, l3, l4, l5, l8, l9);
    }

    public /* synthetic */ C5226p0(Long l, long j, long j2, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? 0L : j, (i & 4) == 0 ? j2 : 0L, (i & 8) != 0 ? null : l2, (i & 16) != 0 ? null : l3, (i & 32) != 0 ? null : l4, (i & 64) != 0 ? null : l5, (i & 128) != 0 ? null : l6, (i & 256) != 0 ? null : l7);
    }
}
