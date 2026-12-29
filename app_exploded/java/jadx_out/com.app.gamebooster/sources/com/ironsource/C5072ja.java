package com.ironsource;

import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.ja */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5072ja {

    /* renamed from: a */
    private final String f35334a;

    /* renamed from: b */
    private final String f35335b;

    public C5072ja(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "advId");
        AbstractC10379bz0.m10865q(str2, "advIdType");
        this.f35334a = str;
        this.f35335b = str2;
    }

    /* renamed from: a */
    public final String m22105a() {
        return this.f35334a;
    }

    /* renamed from: b */
    public final String m22106b() {
        return this.f35335b;
    }

    /* renamed from: c */
    public final String m22107c() {
        return this.f35334a;
    }

    /* renamed from: d */
    public final String m22108d() {
        return this.f35335b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5072ja)) {
            return false;
        }
        C5072ja c5072ja = (C5072ja) obj;
        return AbstractC10379bz0.m10859k(this.f35334a, c5072ja.f35334a) && AbstractC10379bz0.m10859k(this.f35335b, c5072ja.f35335b);
    }

    public int hashCode() {
        return this.f35335b.hashCode() + (this.f35334a.hashCode() * 31);
    }

    public String toString() {
        return AbstractC0804Lz.m4594k("IronSourceAdvId(advId=", this.f35334a, ", advIdType=", this.f35335b, ")");
    }

    /* renamed from: a */
    public final C5072ja m22104a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "advId");
        AbstractC10379bz0.m10865q(str2, "advIdType");
        return new C5072ja(str, str2);
    }

    /* renamed from: a */
    public static /* synthetic */ C5072ja m22103a(C5072ja c5072ja, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c5072ja.f35334a;
        }
        if ((i & 2) != 0) {
            str2 = c5072ja.f35335b;
        }
        return c5072ja.m22104a(str, str2);
    }
}
