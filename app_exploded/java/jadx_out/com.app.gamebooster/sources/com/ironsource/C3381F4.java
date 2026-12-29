package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;

/* renamed from: com.ironsource.F4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3381F4 {

    /* renamed from: a */
    private final String f28392a;

    /* renamed from: b */
    private final String f28393b;

    /* renamed from: c */
    private final String f28394c;

    /* renamed from: d */
    private final String f28395d;

    public C3381F4() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: a */
    public final String m18294a() {
        return this.f28392a;
    }

    /* renamed from: b */
    public final String m18295b() {
        return this.f28393b;
    }

    /* renamed from: c */
    public final String m18296c() {
        return this.f28394c;
    }

    /* renamed from: d */
    public final String m18297d() {
        return this.f28395d;
    }

    /* renamed from: e */
    public final String m18298e() {
        return this.f28395d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3381F4)) {
            return false;
        }
        C3381F4 c3381f4 = (C3381F4) obj;
        return AbstractC10379bz0.m10859k(this.f28392a, c3381f4.f28392a) && AbstractC10379bz0.m10859k(this.f28393b, c3381f4.f28393b) && AbstractC10379bz0.m10859k(this.f28394c, c3381f4.f28394c) && AbstractC10379bz0.m10859k(this.f28395d, c3381f4.f28395d);
    }

    /* renamed from: f */
    public final String m18299f() {
        return this.f28394c;
    }

    /* renamed from: g */
    public final String m18300g() {
        return this.f28392a;
    }

    /* renamed from: h */
    public final String m18301h() {
        return this.f28393b;
    }

    public int hashCode() {
        return this.f28395d.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f28392a.hashCode() * 31, 31, this.f28393b), 31, this.f28394c);
    }

    public String toString() {
        String str = this.f28392a;
        String str2 = this.f28393b;
        return AbstractC8432xM.m35722h(AbstractC13186t92.m34593k("CustomAdapterSettings(customNetworkAdapterName=", str, ", customRewardedVideoAdapterName=", str2, ", customInterstitialAdapterName="), this.f28394c, ", customBannerAdapterName=", this.f28395d, ")");
    }

    public C3381F4(String str, String str2, String str3, String str4) {
        AbstractC10379bz0.m10865q(str, "customNetworkAdapterName");
        AbstractC10379bz0.m10865q(str2, "customRewardedVideoAdapterName");
        AbstractC10379bz0.m10865q(str3, "customInterstitialAdapterName");
        AbstractC10379bz0.m10865q(str4, "customBannerAdapterName");
        this.f28392a = str;
        this.f28393b = str2;
        this.f28394c = str3;
        this.f28395d = str4;
    }

    /* renamed from: a */
    public final C3381F4 m18293a(String str, String str2, String str3, String str4) {
        AbstractC10379bz0.m10865q(str, "customNetworkAdapterName");
        AbstractC10379bz0.m10865q(str2, "customRewardedVideoAdapterName");
        AbstractC10379bz0.m10865q(str3, "customInterstitialAdapterName");
        AbstractC10379bz0.m10865q(str4, "customBannerAdapterName");
        return new C3381F4(str, str2, str3, str4);
    }

    /* renamed from: a */
    public static /* synthetic */ C3381F4 m18292a(C3381F4 c3381f4, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3381f4.f28392a;
        }
        if ((i & 2) != 0) {
            str2 = c3381f4.f28393b;
        }
        if ((i & 4) != 0) {
            str3 = c3381f4.f28394c;
        }
        if ((i & 8) != 0) {
            str4 = c3381f4.f28395d;
        }
        return c3381f4.m18293a(str, str2, str3, str4);
    }

    public /* synthetic */ C3381F4(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
