package com.ironsource;

import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.ga */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5015ga {

    /* renamed from: a */
    private final int f35106a;

    /* renamed from: b */
    private final String f35107b;

    /* renamed from: c */
    private final JSONObject f35108c;

    /* renamed from: d */
    private final C5282s f35109d;

    /* renamed from: e */
    private final C5282s f35110e;

    /* renamed from: f */
    private final C5282s f35111f;

    public C5015ga(int i, String str, JSONObject jSONObject, C5282s c5282s, C5282s c5282s2, C5282s c5282s3) {
        AbstractC10379bz0.m10865q(str, "controllerUrl");
        AbstractC10379bz0.m10865q(jSONObject, "controllerConfig");
        AbstractC10379bz0.m10865q(c5282s, "bannerConfig");
        AbstractC10379bz0.m10865q(c5282s2, "interstitialConfig");
        AbstractC10379bz0.m10865q(c5282s3, "rewardedConfig");
        this.f35106a = i;
        this.f35107b = str;
        this.f35108c = jSONObject;
        this.f35109d = c5282s;
        this.f35110e = c5282s2;
        this.f35111f = c5282s3;
    }

    /* renamed from: a */
    public final int m21811a() {
        return this.f35106a;
    }

    /* renamed from: b */
    public final String m21813b() {
        return this.f35107b;
    }

    /* renamed from: c */
    public final JSONObject m21814c() {
        return this.f35108c;
    }

    /* renamed from: d */
    public final C5282s m21815d() {
        return this.f35109d;
    }

    /* renamed from: e */
    public final C5282s m21816e() {
        return this.f35110e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5015ga)) {
            return false;
        }
        C5015ga c5015ga = (C5015ga) obj;
        return this.f35106a == c5015ga.f35106a && AbstractC10379bz0.m10859k(this.f35107b, c5015ga.f35107b) && AbstractC10379bz0.m10859k(this.f35108c, c5015ga.f35108c) && AbstractC10379bz0.m10859k(this.f35109d, c5015ga.f35109d) && AbstractC10379bz0.m10859k(this.f35110e, c5015ga.f35110e) && AbstractC10379bz0.m10859k(this.f35111f, c5015ga.f35111f);
    }

    /* renamed from: f */
    public final C5282s m21817f() {
        return this.f35111f;
    }

    /* renamed from: g */
    public final C5282s m21818g() {
        return this.f35109d;
    }

    /* renamed from: h */
    public final JSONObject m21819h() {
        return this.f35108c;
    }

    public int hashCode() {
        return this.f35111f.hashCode() + ((this.f35110e.hashCode() + ((this.f35109d.hashCode() + ((this.f35108c.hashCode() + AbstractC13186t92.m34585c(Integer.hashCode(this.f35106a) * 31, 31, this.f35107b)) * 31)) * 31)) * 31);
    }

    /* renamed from: i */
    public final String m21820i() {
        return this.f35107b;
    }

    /* renamed from: j */
    public final C5282s m21821j() {
        return this.f35110e;
    }

    /* renamed from: k */
    public final int m21822k() {
        return this.f35106a;
    }

    /* renamed from: l */
    public final C5282s m21823l() {
        return this.f35111f;
    }

    public String toString() {
        return "IronSourceAdsInitConfig(logLevel=" + this.f35106a + ", controllerUrl=" + this.f35107b + ", controllerConfig=" + this.f35108c + ", bannerConfig=" + this.f35109d + ", interstitialConfig=" + this.f35110e + ", rewardedConfig=" + this.f35111f + ")";
    }

    /* renamed from: a */
    public final C5015ga m21812a(int i, String str, JSONObject jSONObject, C5282s c5282s, C5282s c5282s2, C5282s c5282s3) {
        AbstractC10379bz0.m10865q(str, "controllerUrl");
        AbstractC10379bz0.m10865q(jSONObject, "controllerConfig");
        AbstractC10379bz0.m10865q(c5282s, "bannerConfig");
        AbstractC10379bz0.m10865q(c5282s2, "interstitialConfig");
        AbstractC10379bz0.m10865q(c5282s3, "rewardedConfig");
        return new C5015ga(i, str, jSONObject, c5282s, c5282s2, c5282s3);
    }

    /* renamed from: a */
    public static /* synthetic */ C5015ga m21810a(C5015ga c5015ga, int i, String str, JSONObject jSONObject, C5282s c5282s, C5282s c5282s2, C5282s c5282s3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = c5015ga.f35106a;
        }
        if ((i2 & 2) != 0) {
            str = c5015ga.f35107b;
        }
        if ((i2 & 4) != 0) {
            jSONObject = c5015ga.f35108c;
        }
        if ((i2 & 8) != 0) {
            c5282s = c5015ga.f35109d;
        }
        if ((i2 & 16) != 0) {
            c5282s2 = c5015ga.f35110e;
        }
        if ((i2 & 32) != 0) {
            c5282s3 = c5015ga.f35111f;
        }
        C5282s c5282s4 = c5282s2;
        C5282s c5282s5 = c5282s3;
        return c5015ga.m21812a(i, str, jSONObject, c5282s, c5282s4, c5282s5);
    }
}
