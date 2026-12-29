package com.ironsource;

import com.ironsource.mediationsdk.C5142d;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.I2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3433I2 {

    /* renamed from: a */
    private final String f28605a;

    /* renamed from: b */
    private final C5142d f28606b;

    public C3433I2(String str) {
        AbstractC10379bz0.m10865q(str, C3415H2.f28558s);
        this.f28605a = str;
        this.f28606b = C5142d.m22568b();
    }

    /* renamed from: c */
    private final String m18582c() {
        return this.f28605a;
    }

    /* renamed from: a */
    public final C3433I2 m18583a(String str) {
        AbstractC10379bz0.m10865q(str, C3415H2.f28558s);
        return new C3433I2(str);
    }

    /* renamed from: b */
    public final Map<String, String> m18585b() {
        Map<String, String> m22576b = this.f28606b.m22576b(this.f28605a);
        AbstractC10379bz0.m10864p(m22576b, "getAuctionResponseServerDataParams(...)");
        return m22576b;
    }

    /* renamed from: d */
    public final String m18586d() {
        String m22577c = this.f28606b.m22577c(this.f28605a);
        AbstractC10379bz0.m10864p(m22577c, "getDynamicDemandSourceIdFromServerData(...)");
        return m22577c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3433I2) && AbstractC10379bz0.m10859k(this.f28605a, ((C3433I2) obj).f28605a);
    }

    public int hashCode() {
        return this.f28605a.hashCode();
    }

    public String toString() {
        return AbstractC8323vk.m35203n("AuctionServerData(serverData=", this.f28605a, ")");
    }

    /* renamed from: a */
    public static /* synthetic */ C3433I2 m18581a(C3433I2 c3433i2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3433i2.f28605a;
        }
        return c3433i2.m18583a(str);
    }

    /* renamed from: a */
    public final String m18584a() {
        String m22570a = this.f28606b.m22570a(this.f28605a);
        AbstractC10379bz0.m10864p(m22570a, "getAdmFromServerData(...)");
        return m22570a;
    }
}
