package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.r0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5264r0 {

    /* renamed from: a */
    private final long f37126a;

    /* renamed from: b */
    private final Long f37127b;

    /* renamed from: c */
    private final long f37128c;

    /* renamed from: d */
    private final long f37129d;

    /* renamed from: e */
    private final boolean f37130e;

    /* renamed from: f */
    private final Long f37131f;

    /* renamed from: g */
    private final Long f37132g;

    /* renamed from: h */
    private final Long f37133h;

    /* renamed from: i */
    private final Long f37134i;

    /* renamed from: j */
    private final Long f37135j;

    /* renamed from: k */
    private final Long f37136k;

    /* renamed from: l */
    private final EnumC5207o0 f37137l;

    public C5264r0(long j, Long l, long j2, long j3, boolean z, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, EnumC5207o0 enumC5207o0) {
        this.f37126a = j;
        this.f37127b = l;
        this.f37128c = j2;
        this.f37129d = j3;
        this.f37130e = z;
        this.f37131f = l2;
        this.f37132g = l3;
        this.f37133h = l4;
        this.f37134i = l5;
        this.f37135j = l6;
        this.f37136k = l7;
        this.f37137l = enumC5207o0;
    }

    /* renamed from: a */
    public final long m23500a() {
        return this.f37126a;
    }

    /* renamed from: b */
    public final Long m23502b() {
        return this.f37135j;
    }

    /* renamed from: c */
    public final Long m23503c() {
        return this.f37136k;
    }

    /* renamed from: d */
    public final EnumC5207o0 m23504d() {
        return this.f37137l;
    }

    /* renamed from: e */
    public final Long m23505e() {
        return this.f37127b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5264r0)) {
            return false;
        }
        C5264r0 c5264r0 = (C5264r0) obj;
        return this.f37126a == c5264r0.f37126a && AbstractC10379bz0.m10859k(this.f37127b, c5264r0.f37127b) && this.f37128c == c5264r0.f37128c && this.f37129d == c5264r0.f37129d && this.f37130e == c5264r0.f37130e && AbstractC10379bz0.m10859k(this.f37131f, c5264r0.f37131f) && AbstractC10379bz0.m10859k(this.f37132g, c5264r0.f37132g) && AbstractC10379bz0.m10859k(this.f37133h, c5264r0.f37133h) && AbstractC10379bz0.m10859k(this.f37134i, c5264r0.f37134i) && AbstractC10379bz0.m10859k(this.f37135j, c5264r0.f37135j) && AbstractC10379bz0.m10859k(this.f37136k, c5264r0.f37136k) && this.f37137l == c5264r0.f37137l;
    }

    /* renamed from: f */
    public final long m23506f() {
        return this.f37128c;
    }

    /* renamed from: g */
    public final long m23507g() {
        return this.f37129d;
    }

    /* renamed from: h */
    public final boolean m23508h() {
        return this.f37130e;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.f37126a) * 31;
        Long l = this.f37127b;
        int m34587e = AbstractC13186t92.m34587e(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f((hashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.f37128c), 31, this.f37129d), 31, this.f37130e);
        Long l2 = this.f37131f;
        int hashCode2 = (m34587e + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f37132g;
        int hashCode3 = (hashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f37133h;
        int hashCode4 = (hashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.f37134i;
        int hashCode5 = (hashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.f37135j;
        int hashCode6 = (hashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.f37136k;
        int hashCode7 = (hashCode6 + (l7 == null ? 0 : l7.hashCode())) * 31;
        EnumC5207o0 enumC5207o0 = this.f37137l;
        return hashCode7 + (enumC5207o0 != null ? enumC5207o0.hashCode() : 0);
    }

    /* renamed from: i */
    public final Long m23509i() {
        return this.f37131f;
    }

    /* renamed from: j */
    public final Long m23510j() {
        return this.f37132g;
    }

    /* renamed from: k */
    public final Long m23511k() {
        return this.f37133h;
    }

    /* renamed from: l */
    public final Long m23512l() {
        return this.f37134i;
    }

    /* renamed from: m */
    public final Long m23513m() {
        return this.f37131f;
    }

    /* renamed from: n */
    public final Long m23514n() {
        return this.f37127b;
    }

    /* renamed from: o */
    public final EnumC5207o0 m23515o() {
        return this.f37137l;
    }

    /* renamed from: p */
    public final long m23516p() {
        return this.f37126a;
    }

    /* renamed from: q */
    public final Long m23517q() {
        return this.f37133h;
    }

    /* renamed from: r */
    public final long m23518r() {
        return this.f37129d;
    }

    /* renamed from: s */
    public final Long m23519s() {
        return this.f37134i;
    }

    /* renamed from: t */
    public final Long m23520t() {
        return this.f37136k;
    }

    public String toString() {
        long j = this.f37126a;
        Long l = this.f37127b;
        long j2 = this.f37128c;
        long j3 = this.f37129d;
        boolean z = this.f37130e;
        Long l2 = this.f37131f;
        Long l3 = this.f37132g;
        Long l4 = this.f37133h;
        Long l5 = this.f37134i;
        Long l6 = this.f37135j;
        Long l7 = this.f37136k;
        EnumC5207o0 enumC5207o0 = this.f37137l;
        StringBuilder sb = new StringBuilder("AdSignalsSnapshot(nowSec=");
        sb.append(j);
        sb.append(", lastRequestTimeSec=");
        sb.append(l);
        AbstractC0804Lz.m4607x(sb, ", requestCount=", j2, ", playTimeTotalSec=");
        sb.append(j3);
        sb.append(", isAdShowing=");
        sb.append(z);
        sb.append(", impressionStartTimeSec=");
        sb.append(l2);
        sb.append(", requestCountAtImpression=");
        sb.append(l3);
        sb.append(", playTimeAtImpressionSec=");
        sb.append(l4);
        sb.append(", previousImpressionStartTimeSec=");
        sb.append(l5);
        sb.append(", previousRequestCountAtImpression=");
        sb.append(l6);
        sb.append(", previousPlayTimeAtImpressionSec=");
        sb.append(l7);
        sb.append(", loadTrigger=");
        sb.append(enumC5207o0);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public final Long m23521u() {
        return this.f37135j;
    }

    /* renamed from: v */
    public final long m23522v() {
        return this.f37128c;
    }

    /* renamed from: w */
    public final Long m23523w() {
        return this.f37132g;
    }

    /* renamed from: x */
    public final boolean m23524x() {
        return this.f37130e;
    }

    /* renamed from: y */
    public final JSONObject m23525y() {
        JSONObject putOpt = IronSourceNetworkBridge.jsonObjectInit().put(C4933c7.f34608C0, this.f37126a).putOpt(C4933c7.f34611D0, this.f37127b).put(C4933c7.f34614E0, this.f37128c).put(C4933c7.f34617F0, this.f37129d).put(C4933c7.f34620G0, this.f37130e ? 1 : 0).putOpt(C4933c7.f34623H0, this.f37131f).putOpt(C4933c7.f34626I0, this.f37132g).putOpt(C4933c7.f34629J0, this.f37133h).putOpt(C4933c7.f34632K0, this.f37134i).putOpt(C4933c7.f34635L0, this.f37135j).putOpt(C4933c7.f34638M0, this.f37136k);
        EnumC5207o0 enumC5207o0 = this.f37137l;
        JSONObject putOpt2 = putOpt.putOpt(C4933c7.f34641N0, enumC5207o0 != null ? Integer.valueOf(enumC5207o0.m23191c()) : null);
        AbstractC10379bz0.m10864p(putOpt2, "putOpt(...)");
        return putOpt2;
    }

    /* renamed from: a */
    public final C5264r0 m23501a(long j, Long l, long j2, long j3, boolean z, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, EnumC5207o0 enumC5207o0) {
        return new C5264r0(j, l, j2, j3, z, l2, l3, l4, l5, l6, l7, enumC5207o0);
    }

    public /* synthetic */ C5264r0(long j, Long l, long j2, long j3, boolean z, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, EnumC5207o0 enumC5207o0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, l, j2, j3, z, l2, l3, l4, l5, l6, l7, (i & 2048) != 0 ? null : enumC5207o0);
    }
}
