package com.ironsource;

import com.ironsource.mediationsdk.C5142d;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;
import p000.GD0;
import p000.MA2;

/* renamed from: com.ironsource.K2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3469K2 {

    /* renamed from: a */
    private final List<C3415H2> f28804a;

    /* renamed from: b */
    private final Map<String, C3412H> f28805b;

    /* renamed from: c */
    private final String f28806c;

    /* renamed from: d */
    private final C3415H2 f28807d;

    /* renamed from: e */
    private final JSONObject f28808e;

    /* renamed from: f */
    private final JSONObject f28809f;

    /* renamed from: g */
    private final int f28810g;

    /* renamed from: h */
    private final long f28811h;

    /* renamed from: i */
    private final int f28812i;

    /* renamed from: j */
    private final String f28813j;

    /* renamed from: k */
    private final C5419x6 f28814k;

    public C3469K2(List<C3415H2> list, Map<String, C3412H> map, String str, C3415H2 c3415h2, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2, C5419x6 c5419x6) {
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
        AbstractC10379bz0.m10865q(map, "adInstancePayloads");
        AbstractC10379bz0.m10865q(str, "auctionId");
        this.f28804a = list;
        this.f28805b = map;
        this.f28806c = str;
        this.f28807d = c3415h2;
        this.f28808e = jSONObject;
        this.f28809f = jSONObject2;
        this.f28810g = i;
        this.f28811h = j;
        this.f28812i = i2;
        this.f28813j = str2;
        this.f28814k = c5419x6;
    }

    /* renamed from: a */
    public final List<C3415H2> m18764a() {
        return this.f28804a;
    }

    /* renamed from: b */
    public final String m18765b() {
        return this.f28813j;
    }

    /* renamed from: c */
    public final C5419x6 m18766c() {
        return this.f28814k;
    }

    /* renamed from: d */
    public final Map<String, C3412H> m18767d() {
        return this.f28805b;
    }

    /* renamed from: e */
    public final String m18768e() {
        return this.f28806c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3469K2)) {
            return false;
        }
        C3469K2 c3469k2 = (C3469K2) obj;
        return AbstractC10379bz0.m10859k(this.f28804a, c3469k2.f28804a) && AbstractC10379bz0.m10859k(this.f28805b, c3469k2.f28805b) && AbstractC10379bz0.m10859k(this.f28806c, c3469k2.f28806c) && AbstractC10379bz0.m10859k(this.f28807d, c3469k2.f28807d) && AbstractC10379bz0.m10859k(this.f28808e, c3469k2.f28808e) && AbstractC10379bz0.m10859k(this.f28809f, c3469k2.f28809f) && this.f28810g == c3469k2.f28810g && this.f28811h == c3469k2.f28811h && this.f28812i == c3469k2.f28812i && AbstractC10379bz0.m10859k(this.f28813j, c3469k2.f28813j) && AbstractC10379bz0.m10859k(this.f28814k, c3469k2.f28814k);
    }

    /* renamed from: f */
    public final C3415H2 m18769f() {
        return this.f28807d;
    }

    /* renamed from: g */
    public final JSONObject m18770g() {
        return this.f28808e;
    }

    /* renamed from: h */
    public final JSONObject m18771h() {
        return this.f28809f;
    }

    public int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(AbstractC0804Lz.m4588e(this.f28804a.hashCode() * 31, 31, this.f28805b), 31, this.f28806c);
        C3415H2 c3415h2 = this.f28807d;
        int hashCode = (m34585c + (c3415h2 == null ? 0 : c3415h2.hashCode())) * 31;
        JSONObject jSONObject = this.f28808e;
        int hashCode2 = (hashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.f28809f;
        int m2519a = GD0.m2519a(this.f28812i, AbstractC9327Mm1.m4799f(GD0.m2519a(this.f28810g, (hashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31, 31), 31, this.f28811h), 31);
        String str = this.f28813j;
        int hashCode3 = (m2519a + (str == null ? 0 : str.hashCode())) * 31;
        C5419x6 c5419x6 = this.f28814k;
        return hashCode3 + (c5419x6 != null ? c5419x6.hashCode() : 0);
    }

    /* renamed from: i */
    public final int m18772i() {
        return this.f28810g;
    }

    /* renamed from: j */
    public final long m18773j() {
        return this.f28811h;
    }

    /* renamed from: k */
    public final int m18774k() {
        return this.f28812i;
    }

    /* renamed from: l */
    public final Map<String, C3412H> m18775l() {
        return this.f28805b;
    }

    /* renamed from: m */
    public final String m18776m() {
        return this.f28806c;
    }

    /* renamed from: n */
    public final int m18777n() {
        return this.f28810g;
    }

    /* renamed from: o */
    public final JSONObject m18778o() {
        return this.f28809f;
    }

    /* renamed from: p */
    public final long m18779p() {
        return this.f28811h;
    }

    /* renamed from: q */
    public final C3415H2 m18780q() {
        return this.f28807d;
    }

    /* renamed from: r */
    public final JSONObject m18781r() {
        return this.f28808e;
    }

    /* renamed from: s */
    public final C5419x6 m18782s() {
        return this.f28814k;
    }

    /* renamed from: t */
    public final int m18783t() {
        return this.f28812i;
    }

    public String toString() {
        List<C3415H2> list = this.f28804a;
        Map<String, C3412H> map = this.f28805b;
        String str = this.f28806c;
        C3415H2 c3415h2 = this.f28807d;
        JSONObject jSONObject = this.f28808e;
        JSONObject jSONObject2 = this.f28809f;
        int i = this.f28810g;
        long j = this.f28811h;
        int i2 = this.f28812i;
        String str2 = this.f28813j;
        C5419x6 c5419x6 = this.f28814k;
        StringBuilder sb = new StringBuilder("AuctionSuccessResult(waterfall=");
        sb.append(list);
        sb.append(", adInstancePayloads=");
        sb.append(map);
        sb.append(", auctionId=");
        sb.append(str);
        sb.append(", genericNotifications=");
        sb.append(c3415h2);
        sb.append(", genericParams=");
        sb.append(jSONObject);
        sb.append(", configurations=");
        sb.append(jSONObject2);
        sb.append(", auctionTrial=");
        sb.append(i);
        sb.append(", elapsedTime=");
        sb.append(j);
        MA2.m4664m(i2, ", troubleshootErrorCode=", ", troubleshootErrorMessage=", str2, sb);
        sb.append(", preloadedInstance=");
        sb.append(c5419x6);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public final String m18784u() {
        return this.f28813j;
    }

    /* renamed from: v */
    public final List<C3415H2> m18785v() {
        return this.f28804a;
    }

    /* renamed from: a */
    public final C3469K2 m18763a(List<C3415H2> list, Map<String, C3412H> map, String str, C3415H2 c3415h2, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2, C5419x6 c5419x6) {
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
        AbstractC10379bz0.m10865q(map, "adInstancePayloads");
        AbstractC10379bz0.m10865q(str, "auctionId");
        return new C3469K2(list, map, str, c3415h2, jSONObject, jSONObject2, i, j, i2, str2, c5419x6);
    }

    /* renamed from: a */
    public static /* synthetic */ C3469K2 m18762a(C3469K2 c3469k2, List list, Map map, String str, C3415H2 c3415h2, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2, C5419x6 c5419x6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = c3469k2.f28804a;
        }
        if ((i3 & 2) != 0) {
            map = c3469k2.f28805b;
        }
        if ((i3 & 4) != 0) {
            str = c3469k2.f28806c;
        }
        if ((i3 & 8) != 0) {
            c3415h2 = c3469k2.f28807d;
        }
        if ((i3 & 16) != 0) {
            jSONObject = c3469k2.f28808e;
        }
        if ((i3 & 32) != 0) {
            jSONObject2 = c3469k2.f28809f;
        }
        if ((i3 & 64) != 0) {
            i = c3469k2.f28810g;
        }
        if ((i3 & 128) != 0) {
            j = c3469k2.f28811h;
        }
        if ((i3 & 256) != 0) {
            i2 = c3469k2.f28812i;
        }
        if ((i3 & 512) != 0) {
            str2 = c3469k2.f28813j;
        }
        if ((i3 & 1024) != 0) {
            c5419x6 = c3469k2.f28814k;
        }
        C5419x6 c5419x62 = c5419x6;
        int i4 = i2;
        long j2 = j;
        JSONObject jSONObject3 = jSONObject2;
        int i5 = i;
        C3415H2 c3415h22 = c3415h2;
        JSONObject jSONObject4 = jSONObject;
        String str3 = str;
        return c3469k2.m18763a(list, map, str3, c3415h22, jSONObject4, jSONObject3, i5, j2, i4, str2, c5419x62);
    }

    public /* synthetic */ C3469K2(List list, Map map, String str, C3415H2 c3415h2, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2, C5419x6 c5419x6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, map, str, c3415h2, jSONObject, jSONObject2, i, j, i2, str2, (i3 & 1024) != 0 ? null : c5419x6);
    }
}
