package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.GD0;

/* renamed from: com.ironsource.E2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3361E2 {

    /* renamed from: a */
    private final String f28326a;

    /* renamed from: b */
    private final JSONObject f28327b;

    /* renamed from: c */
    private final C3415H2 f28328c;

    /* renamed from: d */
    private final int f28329d;

    /* renamed from: e */
    private final String f28330e;

    public C3361E2(String str, JSONObject jSONObject, C3415H2 c3415h2, int i, String str2) {
        AbstractC10379bz0.m10865q(str, "auctionId");
        AbstractC10379bz0.m10865q(str2, IronSourceConstants.AUCTION_FALLBACK);
        this.f28326a = str;
        this.f28327b = jSONObject;
        this.f28328c = c3415h2;
        this.f28329d = i;
        this.f28330e = str2;
    }

    /* renamed from: a */
    public final String m18188a() {
        return this.f28326a;
    }

    /* renamed from: b */
    public final JSONObject m18189b() {
        return this.f28327b;
    }

    /* renamed from: c */
    public final C3415H2 m18190c() {
        return this.f28328c;
    }

    /* renamed from: d */
    public final int m18191d() {
        return this.f28329d;
    }

    /* renamed from: e */
    public final String m18192e() {
        return this.f28330e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3361E2)) {
            return false;
        }
        C3361E2 c3361e2 = (C3361E2) obj;
        return AbstractC10379bz0.m10859k(this.f28326a, c3361e2.f28326a) && AbstractC10379bz0.m10859k(this.f28327b, c3361e2.f28327b) && AbstractC10379bz0.m10859k(this.f28328c, c3361e2.f28328c) && this.f28329d == c3361e2.f28329d && AbstractC10379bz0.m10859k(this.f28330e, c3361e2.f28330e);
    }

    /* renamed from: f */
    public final String m18193f() {
        return this.f28330e;
    }

    /* renamed from: g */
    public final String m18194g() {
        return this.f28326a;
    }

    /* renamed from: h */
    public final JSONObject m18195h() {
        return this.f28327b;
    }

    public int hashCode() {
        int hashCode = this.f28326a.hashCode() * 31;
        JSONObject jSONObject = this.f28327b;
        int hashCode2 = (hashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        C3415H2 c3415h2 = this.f28328c;
        return this.f28330e.hashCode() + GD0.m2519a(this.f28329d, (hashCode2 + (c3415h2 != null ? c3415h2.hashCode() : 0)) * 31, 31);
    }

    /* renamed from: i */
    public final int m18196i() {
        return this.f28329d;
    }

    /* renamed from: j */
    public final C3415H2 m18197j() {
        return this.f28328c;
    }

    public String toString() {
        String str = this.f28326a;
        JSONObject jSONObject = this.f28327b;
        C3415H2 c3415h2 = this.f28328c;
        int i = this.f28329d;
        String str2 = this.f28330e;
        StringBuilder sb = new StringBuilder("AuctionResponseData(auctionId=");
        sb.append(str);
        sb.append(", auctionResponseGenericParam=");
        sb.append(jSONObject);
        sb.append(", genericNotifications=");
        sb.append(c3415h2);
        sb.append(", auctionTrial=");
        sb.append(i);
        sb.append(", auctionFallback=");
        return AbstractC0804Lz.m4595l(str2, ")", sb);
    }

    /* renamed from: a */
    public final C3361E2 m18187a(String str, JSONObject jSONObject, C3415H2 c3415h2, int i, String str2) {
        AbstractC10379bz0.m10865q(str, "auctionId");
        AbstractC10379bz0.m10865q(str2, IronSourceConstants.AUCTION_FALLBACK);
        return new C3361E2(str, jSONObject, c3415h2, i, str2);
    }

    /* renamed from: a */
    public static /* synthetic */ C3361E2 m18186a(C3361E2 c3361e2, String str, JSONObject jSONObject, C3415H2 c3415h2, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c3361e2.f28326a;
        }
        if ((i2 & 2) != 0) {
            jSONObject = c3361e2.f28327b;
        }
        if ((i2 & 4) != 0) {
            c3415h2 = c3361e2.f28328c;
        }
        if ((i2 & 8) != 0) {
            i = c3361e2.f28329d;
        }
        if ((i2 & 16) != 0) {
            str2 = c3361e2.f28330e;
        }
        String str3 = str2;
        C3415H2 c3415h22 = c3415h2;
        return c3361e2.m18187a(str, jSONObject, c3415h22, i, str3);
    }
}
