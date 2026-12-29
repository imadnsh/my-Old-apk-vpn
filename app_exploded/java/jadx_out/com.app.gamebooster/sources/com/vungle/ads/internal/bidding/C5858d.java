package com.vungle.ads.internal.bidding;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.bidding.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5858d {

    /* renamed from: a */
    public final String f41626a;

    /* renamed from: b */
    public final String f41627b;

    public C5858d(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "bidToken");
        AbstractC10379bz0.m10865q(str2, "errorMessage");
        this.f41626a = str;
        this.f41627b = str2;
    }

    /* renamed from: a */
    public final String m27632a() {
        return this.f41626a;
    }

    /* renamed from: b */
    public final String m27633b() {
        return this.f41627b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5858d)) {
            return false;
        }
        C5858d c5858d = (C5858d) obj;
        return AbstractC10379bz0.m10859k(this.f41626a, c5858d.f41626a) && AbstractC10379bz0.m10859k(this.f41627b, c5858d.f41627b);
    }

    public final int hashCode() {
        return this.f41627b.hashCode() + (this.f41626a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("BiddingTokenInfo(bidToken=");
        m17298a.append(this.f41626a);
        m17298a.append(", errorMessage=");
        return AbstractC5857c.m27631a(m17298a, this.f41627b, ')');
    }
}
